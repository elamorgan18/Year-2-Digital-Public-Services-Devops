package uk.ac.cf.spring.ase_25_team_2.results;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ResultsPageController {

    public ResultsPageController() {
    }

    @GetMapping("/results")
    public String getResultsPage() {
        return "results/results";
    }
}
