package uk.ac.cf.spring.ase_25_team_2.learning;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import uk.ac.cf.spring.ase_25_team_2.results.OutcomeScoreDTO;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import uk.ac.cf.spring.ase_25_team_2.users.UserService;
import uk.ac.cf.spring.ase_25_team_2.outcome.Outcome;

import java.security.Principal;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Controller
public class LearningController {

    private final LearningService learningService;
    private final LearningOutcomeScoringService scoringService;
    private final UserService userService;

    public LearningController(
            LearningService learningService,
            LearningOutcomeScoringService scoringService,
            UserService userService
    ) {
        this.learningService = learningService;
        this.scoringService = scoringService;
        this.userService = userService;
    }

    @GetMapping("/learning")
    public String showLearningPage(Model model, Principal principal) {

        User user = userService.findByUsername(principal.getName());

        // Get scores
        List<OutcomeScoreDTO> scores = scoringService.getScoresForUser(user);

        // Weak outcomes (1–2)
        List<OutcomeScoreDTO> weakOutcomes = scores.stream()
                .filter(OutcomeScoreDTO::isCompleted)
                .filter(s -> s.getScore() <= 2)
                .collect(Collectors.toList());

        // Moderate outcomes (3/5)
        List<OutcomeScoreDTO> moderateOutcomes = scores.stream()
                .filter(OutcomeScoreDTO::isCompleted)
                .filter(s -> s.getScore() == 3)
                .collect(Collectors.toList());

        List<OutcomeScoreDTO> visibleOutcomes = Stream.concat(
                weakOutcomes.stream(),
                moderateOutcomes.stream()
        ).collect(Collectors.toList());

        // Get all resources
        Map<String, List<Resource>> allResources = learningService.getAllResourcesByOutcome();

        // Filter resources for visible outcomes
        Map<String, List<Resource>> resourcesForVisibleOutcomes = allResources.entrySet().stream()
                .filter(entry -> visibleOutcomes.stream()
                        .anyMatch(score -> score.getOutcomeTitle().equals(entry.getKey())))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        // Descriptions
        Map<String, String> descriptionsByTitle = new HashMap<>();
        for (Outcome outcome : learningService.getAllOutcomes()) {
            descriptionsByTitle.put(outcome.getTitle(), outcome.getDescription());
        }

        model.addAttribute("visibleOutcomes", visibleOutcomes);
        model.addAttribute("resourcesByOutcome", resourcesForVisibleOutcomes);
        model.addAttribute("descriptionsByTitle", descriptionsByTitle);

        return "learning/learning";
    }
}