package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class AssessmentItemController {

    // We only need the Repository, as the service methods can be replaced by direct repo calls for simplicity
    private final AssessmentItemRepository repository;

    public AssessmentItemController(AssessmentItemRepository repository) {
        this.repository = repository;
    }

    // FRAME 2/3: Display Question - USES INDEX (0, 1, 2...)
    @GetMapping("/assessment/question/{index}")
    public String showQuestion(
            @PathVariable int index, // This is the position in the list (0-based)
            @RequestParam Long outcomeId, // The ID of the selected assessment topic
            Model model) {

        // 1. Fetch ALL relevant questions for the selected assessment topic
        List<AssessmentItem> questions = repository.findByOutcomeIdOrderByIdAsc(outcomeId);

        // 2. Validate index (Check boundaries: ensures flow is scoped to the topic list)
        if (questions.isEmpty() || index < 0 || index >= questions.size()) {
            return "redirect:/assessment/dashboard"; // STOP: Assessment complete or invalid link
        }

        AssessmentItem currentQuestion = questions.get(index);
        long totalQuestions = questions.size(); // Total questions for this specific topic

        // Progress is based on position: (index + 1) / total
        int progress = (int) (((double) (index + 1) / totalQuestions) * 100);

        model.addAttribute("question", currentQuestion);
        model.addAttribute("progress", progress);
        model.addAttribute("currentIndex", index); // Pass the index back for navigation
        model.addAttribute("outcomeId", outcomeId);
        model.addAttribute("totalQuestions", totalQuestions);

        return "assessment/question";
    }

    // Handle Form Submission (Next Button Logic and Stop Condition)
    @PostMapping("/assessment/submit")
    public String submitAnswer(
            @RequestParam int currentIndex, // Receive the current index
            @RequestParam Long outcomeId) {

        // 1. Fetch all questions for the current outcome
        List<AssessmentItem> questions = repository.findByOutcomeIdOrderByIdAsc(outcomeId);
        int nextIndex = currentIndex + 1;

        // 2. STOP CONDITION: Check if the next index is out of bounds for THIS TOPIC'S LIST
        if (nextIndex >= questions.size()) {
            // STOP: Assessment complete for this specific outcome
            return "redirect:/assessment/dashboard";
        }

        // 3. Continue: Redirect to the next index, passing the outcomeId
        return "redirect:/assessment/question/" + nextIndex + "?outcomeId=" + outcomeId;
    }
}
