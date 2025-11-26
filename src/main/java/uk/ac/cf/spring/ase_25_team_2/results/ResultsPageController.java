package uk.ac.cf.spring.ase_25_team_2.results;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ResultsPageController {

    private final ResultsService resultsService;

    public ResultsPageController(ResultsService resultsService) {
        this.resultsService = resultsService;
    }

    @GetMapping("/results")
    public String getResultsPage(Model model) {
        model.addAttribute("categoryScores", resultsService.getCategoryScores());
        return "results/results";
    }
}
