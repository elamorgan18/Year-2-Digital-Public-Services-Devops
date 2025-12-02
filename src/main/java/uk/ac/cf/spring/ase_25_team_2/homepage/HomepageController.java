package uk.ac.cf.spring.ase_25_team_2.homepage;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import uk.ac.cf.spring.ase_25_team_2.users.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class HomepageController {

    private final UserRepository userRepository;

    public HomepageController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/homepage")
    public String homepage(Model model) {
        return "homepage/homepage";
    }

    @GetMapping("/manager/homepage")
    public String managerHomepage(Model model) {
        return "teams/my-team-list";
    }

    @GetMapping("/admin/homepage")
    public String adminHomepage(Model model) {

        // All users for the table
        List<User> users = userRepository.findAll();

        for (User user : users) {
            String authority = userRepository.findAuthorityByUsername(user.getUsername());
            user.setAuthority(authority);
        }
        model.addAttribute("users", users);

        List<User> managerCandidates = users.stream()
                .filter(u -> "ROLE_MANAGER".equals(u.getAuthority()))
                .collect(Collectors.toList());
        model.addAttribute("managerCandidates", managerCandidates);

        return "homepage/admin-homepage";
    }

    @PostMapping("/admin/users/update-role")
    public String updateUserRole(@RequestParam("username") String username,
                                 @RequestParam("authority") String authority,
                                 RedirectAttributes redirectAttributes) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + username));

        Long roleId = userRepository.findRoleIdByName(authority);
        userRepository.updateUserRole(user.getId(), roleId);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Updated role for " + username + " to " + authority
        );

        return "redirect:/admin/homepage";
    }

    @PostMapping("/admin/users/promote-manager")
    public String promoteManagerToAdmin(@RequestParam("username") String username,
                                        RedirectAttributes redirectAttributes) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + username));

        Long adminRoleId = userRepository.findRoleIdByName("ROLE_ADMIN");
        userRepository.updateUserRole(user.getId(), adminRoleId);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Promoted " + username + " to ROLE_ADMIN"
        );

        return "redirect:/admin/homepage";
    }
}
