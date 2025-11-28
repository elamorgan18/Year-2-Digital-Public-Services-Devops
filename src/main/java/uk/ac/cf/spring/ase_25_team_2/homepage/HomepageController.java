package uk.ac.cf.spring.ase_25_team_2.homepage;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomepageController {
    @GetMapping("/homepage")
    public String homepage(Model model) {
        return "/homepage/homepage";
    }

    @GetMapping("/manager/homepage")
    public String managerHomepage(Model model) {
        return "/homepage/manager-homepage";
    }

    @GetMapping("/admin/homepage")
    public String adminHomepage(Model model) {
        return "/homepage/admin-homepage";
    }
}
