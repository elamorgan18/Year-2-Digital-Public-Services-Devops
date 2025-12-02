package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import uk.ac.cf.spring.ase_25_team_2.users.UserRepository;

import java.util.List;
import java.util.Optional;

@Controller
public class AssessmentItemController {

    private final AssessmentItemRepository repository;
    private final UserAssessmentStatusRepository statusRepository;
    private final UserRepository userRepository;

    public AssessmentItemController(
            AssessmentItemRepository repository,
            UserAssessmentStatusRepository statusRepository,
            UserRepository userRepository) {
        this.repository = repository;
        this.statusRepository = statusRepository;
        this.userRepository = userRepository;
    }

    // Display Question
    @GetMapping("/assessment/question/{index}")
    public String showQuestion(
            @PathVariable int index,
            @RequestParam Long outcomeId,
            Model model) {

        List<AssessmentItem> questions = repository.findByOutcomeIdOrderByIdAsc(outcomeId);

        if (questions.isEmpty() || index < 0 || index >= questions.size()) {
            return "redirect:/assessment/dashboard";
        }

        AssessmentItem currentQuestion = questions.get(index);
        long totalQuestions = questions.size();
        int progress = (int) (((double) (index + 1) / totalQuestions) * 100);

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Optional<User> userOpt = userRepository.findByUsername(auth.getName());

        if (userOpt.isPresent()) {
            UserAssessmentStatusId statusId = new UserAssessmentStatusId();
            statusId.setUser(userOpt.get().getId());
            statusId.setAssessmentItem(currentQuestion.getId());

            Optional<UserAssessmentStatus> savedStatus = statusRepository.findById(statusId);
            savedStatus.ifPresent(status -> model.addAttribute("previousAnswer", status.getStatusLevel()));
        }

        model.addAttribute("question", currentQuestion);
        model.addAttribute("progress", progress);
        model.addAttribute("currentIndex", index);
        model.addAttribute("outcomeId", outcomeId);
        model.addAttribute("totalQuestions", totalQuestions);

        return "assessment/question";
    }

    // Handle Submission and Redirect
    @PostMapping("/assessment/submit")
    public String submitAnswer(
            @RequestParam int currentIndex,
            @RequestParam Long outcomeId,
            @RequestParam Long questionId,
            @RequestParam String userAnswer) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Optional<User> userOpt = userRepository.findByUsername(auth.getName());

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            Optional<AssessmentItem> itemOpt = repository.findById(questionId);

            if (itemOpt.isPresent()) {
                AssessmentItem item = itemOpt.get();
                UserAssessmentStatusId existingId = new UserAssessmentStatusId();
                existingId.setUser(user.getId());
                existingId.setAssessmentItem(questionId);

                UserAssessmentStatus status = statusRepository.findById(existingId)
                        .orElseGet(UserAssessmentStatus::new);

                status.setUser(user);
                status.setAssessmentItem(item);
                status.setComplete(true);
                status.setStatusLevel(userAnswer);

                statusRepository.save(status);
            }
        }

        // Check if this was the last question
        List<AssessmentItem> questions = repository.findByOutcomeIdOrderByIdAsc(outcomeId);
        int nextIndex = currentIndex + 1;

        if (nextIndex >= questions.size()) {
            // FIX: Pass outcomeId so the completion page can find the title and last index
            return "redirect:/assessment/outcome-completion?outcomeId=" + outcomeId;
        }

        return "redirect:/assessment/question/" + nextIndex + "?outcomeId=" + outcomeId;
    }

    // NEW: Handler for the simple completion page
    @GetMapping("/assessment/outcome-completion")
    public String showCompletionPage(@RequestParam Long outcomeId, Model model) {

        List<AssessmentItem> questions = repository.findByOutcomeIdOrderByIdAsc(outcomeId);
        if (questions.isEmpty()) {
            return "redirect:/assessment/dashboard";
        }

        // Get info for the view
        String title = "Assessment Outcome";
        if (questions.get(0).getOutcome() != null) {
            title = questions.get(0).getOutcome().getTitle();
        }
        int lastIndex = questions.size() - 1;

        model.addAttribute("outcomeTitle", title);
        model.addAttribute("lastIndex", lastIndex);
        model.addAttribute("outcomeId", outcomeId);

        return "assessment/outcome-completion";
    }
}

