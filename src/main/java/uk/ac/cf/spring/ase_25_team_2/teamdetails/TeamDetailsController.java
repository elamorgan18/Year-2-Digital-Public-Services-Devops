package uk.ac.cf.spring.ase_25_team_2.teamdetails;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TeamDetailsController {

    @GetMapping("/team-details")
    public String teamDetails() {
        return "teams/team-details"; // path matches your templates/teams folder
    }

}
