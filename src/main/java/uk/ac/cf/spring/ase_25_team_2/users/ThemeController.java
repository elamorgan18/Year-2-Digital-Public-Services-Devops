package uk.ac.cf.spring.ase_25_team_2.users;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
public class ThemeController {

    private final UserService userService;

    public ThemeController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/api/theme")
    public ResponseEntity<Void> updateTheme(@RequestParam("theme") String theme, Principal principal) {
        if (principal != null) {
            userService.updateUserTheme(principal.getName(), theme);
        }
        return ResponseEntity.ok().build();
    }

    // --- NEW ENDPOINT ---
    @PostMapping("/api/high-contrast")
    public ResponseEntity<Void> updateHighContrast(@RequestParam("enabled") Boolean enabled, Principal principal) {
        if (principal != null) {
            userService.updateUserHighContrast(principal.getName(), enabled);
        }
        return ResponseEntity.ok().build();
    }

    @PostMapping("/api/language")
    public ResponseEntity<Void> updateLanguage(@RequestParam("lang") String lang, Principal principal) {
        if (principal != null) {
            userService.updateUserLanguage(principal.getName(), lang);
        }
        return ResponseEntity.ok().build();
    }
}
