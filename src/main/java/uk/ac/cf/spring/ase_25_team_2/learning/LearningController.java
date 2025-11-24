package uk.ac.cf.spring.ase_25_team_2.learning;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import uk.ac.cf.spring.ase_25_team_2.outcome.Outcome;
import uk.ac.cf.spring.ase_25_team_2.outcome.OutcomeRepository;

import java.util.List;

@Controller
public class LearningController {

    private final OutcomeRepository outcomeRepository;

    public LearningController(OutcomeRepository outcomeRepository) {
        this.outcomeRepository = outcomeRepository;
    }

    @GetMapping("/learning")
    public String showLearningPage(Model model) {
        // Get all outcomes from the database
        List<Outcome> outcomes = outcomeRepository.findAll();

        // Add them to the model so Thymeleaf can loop over them
        model.addAttribute("outcomes", outcomes);

        return "learning/learning";
    }
}
