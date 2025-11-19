package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
public class AssessmentItemController {

    private final AssessmentItemService service;
    private final AssessmentItemRepository repository; // Need direct repository access

    public AssessmentItemController(AssessmentItemService service, AssessmentItemRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    // FRAME 2/3: Display Question (GET)
    @GetMapping("/assessment/question/{id}")
    public String showQuestion(@PathVariable Long id, @RequestParam Long outcomeId, Model model) {
        Optional<AssessmentItem> itemOptional = service.getQuestionById(id);

        if (itemOptional.isEmpty()) {
            return "redirect:/assessment/dashboard";
        }

        long totalQuestions = service.getTotalQuestionsCount();
        int progress = (totalQuestions > 0) ? (int) (((double) id / totalQuestions) * 100) : 0;

        model.addAttribute("question", itemOptional.get());
        model.addAttribute("progress", progress);
        model.addAttribute("outcomeId", outcomeId);
        model.addAttribute("totalQuestions", totalQuestions); // Useful for progress calculation

        return "assessment/question";
    }

    // Handle Form Submission (Next Button Logic)
    @PostMapping("/assessment/submit")
    public String submitAnswer(@RequestParam Long questionId, @RequestParam Long outcomeId) {

        long nextId = questionId + 1;

        // 1. Find the next potential question item
        Optional<AssessmentItem> nextItemOptional = service.getQuestionById(nextId);

        if (nextItemOptional.isPresent()) {
            AssessmentItem nextItem = nextItemOptional.get();

            // 2. CRITICAL FIX: Check if the next item belongs to the current assessment topic
            // This ensures the flow stops at the end of the selected assessment.
            if (nextItem.getOutcome().getId().equals(outcomeId)) {
                // Yes, continue the flow within the current assessment
                return "redirect:/assessment/question/" + nextItem.getId() + "?outcomeId=" + outcomeId;
            }
        }

        // 3. If next item is non-existent OR belongs to a different outcome, assessment is complete.
        return "redirect:/assessment/dashboard";
    }
}
