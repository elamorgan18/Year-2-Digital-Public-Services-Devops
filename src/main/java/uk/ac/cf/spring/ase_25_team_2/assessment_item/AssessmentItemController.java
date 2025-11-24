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

    // FRAME 2/3: Display Question - USES INDEX (0, 1, 2...)
    @GetMapping("/assessment/question/{index}")
    public String showQuestion(
            @PathVariable int index,
            @RequestParam Long outcomeId,
            Model model) {

        // 1. Fetch ALL relevant questions for the selected assessment topic
        List<AssessmentItem> questions = repository.findByOutcomeIdOrderByIdAsc(outcomeId);

        // 2. Validate index
        if (questions.isEmpty() || index < 0 || index >= questions.size()) {
            return "redirect:/assessment/dashboard";
        }

        AssessmentItem currentQuestion = questions.get(index);
        long totalQuestions = questions.size();

        // Progress is based on position: (index + 1) / total
        int progress = (int) (((double) (index + 1) / totalQuestions) * 100);

        // 3. LOAD PREVIOUS STATUS/ANSWER
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Optional<User> userOpt = userRepository.findByUsername(auth.getName());

        if (userOpt.isPresent()) {
            // Find the previously saved status for this specific user and question
            UserAssessmentStatusId statusId = new UserAssessmentStatusId();
            statusId.setUser(userOpt.get().getId());
            statusId.setAssessmentItem(currentQuestion.getId());

            Optional<UserAssessmentStatus> savedStatus = statusRepository.findById(statusId);

            // Pass the previous answer to the template (e.g., "YES", "NO", or null)
            savedStatus.ifPresent(status -> model.addAttribute("previousAnswer", status.getStatusLevel()));
        }


        model.addAttribute("question", currentQuestion);
        model.addAttribute("progress", progress);
        model.addAttribute("currentIndex", index);
        model.addAttribute("outcomeId", outcomeId);
        model.addAttribute("totalQuestions", totalQuestions);

        return "assessment/question";
    }

    // Handle Form Submission (Next Button Logic and Stop Condition)
    @PostMapping("/assessment/submit")
    public String submitAnswer(
            @RequestParam int currentIndex,
            @RequestParam Long outcomeId,
            @RequestParam Long questionId,
            @RequestParam String userAnswer) {

        // 1. **SAVE THE USER'S ANSWER STATUS**
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        Optional<User> userOpt = userRepository.findByUsername(username);

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            Optional<AssessmentItem> itemOpt = repository.findById(questionId);

            if (itemOpt.isPresent()) {
                AssessmentItem item = itemOpt.get();

                // Check if status already exists (for returning users/re-submitting)
                UserAssessmentStatusId existingId = new UserAssessmentStatusId();
                existingId.setUser(user.getId());
                existingId.setAssessmentItem(questionId);

                UserAssessmentStatus status = statusRepository.findById(existingId)
                        .orElseGet(UserAssessmentStatus::new);

                // Set the composite key components if new
                status.setUser(user);
                status.setAssessmentItem(item);

                // The status is completed for this item as an answer was provided
                status.setComplete(true);
                status.setStatusLevel(userAnswer);

                statusRepository.save(status);
            }
        }


        // 2. **HANDLE NAVIGATION**
        List<AssessmentItem> questions = repository.findByOutcomeIdOrderByIdAsc(outcomeId);
        int nextIndex = currentIndex + 1;
        long totalQuestions = questions.size();


        // 3. CHECK FOR ASSESSMENT COMPLETION
        if (nextIndex >= totalQuestions) {
            // Assess all questions for this outcome and potentially mark the outcome as COMPLETE

            // NOTE: For simplicity, the final redirect is to the dashboard.
            // In a full application, you would update the overall assessment status here.
            return "redirect:/assessment/dashboard";
        }

        // 4. Continue: Redirect to the next index
        return "redirect:/assessment/question/" + nextIndex + "?outcomeId=" + outcomeId;
    }
}

