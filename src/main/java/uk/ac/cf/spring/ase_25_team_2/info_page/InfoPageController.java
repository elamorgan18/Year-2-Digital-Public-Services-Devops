package uk.ac.cf.spring.ase_25_team_2.info_page;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InfoPageController {

    @GetMapping("/info-page")
    public String showInfoPage(Model model) {
        return "info-page/info";
    }
}
