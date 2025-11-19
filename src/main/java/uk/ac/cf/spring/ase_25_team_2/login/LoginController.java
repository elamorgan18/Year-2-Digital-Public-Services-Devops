package uk.ac.cf.spring.ase_25_team_2.login;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
    @GetMapping("/login")
    public String loginPage() {
        // just serves the page, no logic for now
        return "login/login";
    }
}
