package uk.ac.cf.spring.ase_25_team_2.config;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import uk.ac.cf.spring.ase_25_team_2.users.UserService;

@ControllerAdvice
public class GlobalControllerAdvice {

    private final UserService userService;

    public GlobalControllerAdvice(UserService userService) {
        this.userService = userService;
    }

    @ModelAttribute("userTheme")
    public String populateTheme(Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
            User user = userService.findByUsername(authentication.getName());
            if (user != null && user.getTheme() != null) {
                return user.getTheme();
            }
        }
        return "light";
    }

    @ModelAttribute("userHighContrast")
    public Boolean populateHighContrast(Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
            User user = userService.findByUsername(authentication.getName());
            if (user != null && user.getHighContrast() != null) {
                return user.getHighContrast();
            }
        }
        return false;
    }

    // --- NEW METHOD: Get Full Name ---
    @ModelAttribute("userFullName")
    public String populateUserFullName(Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
            User user = userService.findByUsername(authentication.getName());
            if (user != null && user.getFullName() != null) {
                return user.getFullName(); // Returns "John Smith" instead of "jsmith@email.com"
            }
        }
        return "User"; // Fallback
    }
}
