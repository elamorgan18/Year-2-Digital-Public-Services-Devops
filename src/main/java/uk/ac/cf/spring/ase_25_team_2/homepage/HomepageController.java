package uk.ac.cf.spring.ase_25_team_2.homepage;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import uk.ac.cf.spring.ase_25_team_2.users.UserRepository;

import java.util.List;

@Controller
public class HomepageController {

    private final UserRepository userRepository;

    public HomepageController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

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

        List<User> users = userRepository.findAll();

        for (User user : users) {
            String authority = userRepository.findAuthorityByUsername(user.getUsername());
            user.setAuthority(authority);
        }

        model.addAttribute("users", users);
        return "/homepage/admin-homepage";
    }
}

