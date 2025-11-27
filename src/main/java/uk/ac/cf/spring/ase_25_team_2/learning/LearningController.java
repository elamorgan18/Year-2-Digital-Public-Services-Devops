package uk.ac.cf.spring.ase_25_team_2.learning;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import uk.ac.cf.spring.ase_25_team_2.outcome.Outcome;

import java.util.List;

@Controller
public class LearningController {

    private final LearningService learningService;

    public LearningController(LearningService learningService) {
        this.learningService = learningService;
    }

    @GetMapping("/learning")
    public String showLearningPage(Model model) {
        // Use your service instead of going directly to the repository
        List<Outcome> outcomes = learningService.getAllOutcomes();

        model.addAttribute("outcomes", outcomes);
        return "learning/learning";
    }
}
