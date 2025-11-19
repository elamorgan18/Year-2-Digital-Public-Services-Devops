package uk.ac.cf.spring.ase_25_team_2.outcome;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.AssessmentItem;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.AssessmentItemRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
public class OutcomeController {

    private final OutcomeRepository outcomeRepository;
    private final AssessmentItemRepository itemRepository;

    public OutcomeController(OutcomeRepository outcomeRepository, AssessmentItemRepository itemRepository) {
        this.outcomeRepository = outcomeRepository;
        this.itemRepository = itemRepository;
    }

    // FRAME 1: Assessment Selection Dashboard
    @GetMapping("/assessment/dashboard")
    public String showDashboard(Model model) {

        List<Outcome> outcomes = outcomeRepository.findAll();

        // Map Outcome entities to DTOs, fetching the actual starting item ID for the link
        List<AssessmentDashboardItemDTO> assessments = outcomes.stream()
                .map(outcome -> {
                    // Find the first question item ID for this assessment topic (Outcome)
                    Optional<AssessmentItem> firstItem = itemRepository.findFirstByOutcomeIdOrderByIdAsc(outcome.getId());
                    // The flow now starts at the first item's ID, and passes the Outcome ID
                    // If no item exists, setting it to 0L will cause the showQuestion method to redirect.
                    Long startId = firstItem.map(AssessmentItem::getId).orElse(0L);

                    return new AssessmentDashboardItemDTO(
                            outcome.getTitle(),
                            startId,
                            outcome.getId() // PASS THE OUTCOME ID FOR LINKING
                    );
                })
                .collect(Collectors.toList());

        model.addAttribute("assessments", assessments);
        return "assessment/dashboard";
    }
    // ... (Other methods omitted)
}
