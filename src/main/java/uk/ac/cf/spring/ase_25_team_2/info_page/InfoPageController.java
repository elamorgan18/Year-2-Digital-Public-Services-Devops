package uk.ac.cf.spring.ase_25_team_2.info_page;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import uk.ac.cf.spring.ase_25_team_2.users.User;

import java.security.Principal;

@Controller
public class InfoPageController {

    private final InfoPageService service;

    public InfoPageController(InfoPageService service) {
        this.service = service;
    }

    @GetMapping("/personal-details")
    public String showInfoPage(Principal principal, Model model) {
        String username = principal == null ? null : principal.getName();
        User user = username == null ? null : service.getForUser(username);
        if (user != null) {
            model.addAttribute("name", user.getFullName());
            model.addAttribute("email", user.getEmail());
            model.addAttribute("phone", user.getTelephone());
        } else {
            model.addAttribute("name", "");
            model.addAttribute("email", "");
            model.addAttribute("phone", "");
        }
        return "info-page/info";
    }

    @PostMapping("/personal-details/submit")
    public String submitInfoPage(@RequestParam String name,
                                 @RequestParam String email,
                                 @RequestParam(required = false) String phone,
                                 Principal principal,
                                 Model model) {
        String username = principal == null ? null : principal.getName();
        if (username == null) {
            model.addAttribute("error", "User not authenticated");
            model.addAttribute("name", name);
            model.addAttribute("email", email);
            model.addAttribute("phone", phone);
            return "info-page/info";
        }

        String trimmedName = name == null ? "" : name.trim();
        String trimmedEmail = email == null ? "" : email.trim();
        String trimmedPhone = phone == null ? "" : phone.trim();

        User user = new User();
        user.setFullName(trimmedName);
        user.setEmail(trimmedEmail);
        user.setTelephone(trimmedPhone);

        boolean saved = service.updateUserInfo(username, user);
        if (!saved) {
            model.addAttribute("error", "Please provide valid Name, Email and UK phone number");
            model.addAttribute("name", trimmedName);
            model.addAttribute("email", trimmedEmail);
            model.addAttribute("phone", trimmedPhone);
            return "info-page/info";
        }
        return "redirect:/personal-details";
    }

    // --- CHANGE PASSWORD ENDPOINT ---
    @PostMapping("/personal-details/change-password")
    public String changePassword(@RequestParam String currentPassword,
                                 @RequestParam String newPassword,
                                 @RequestParam String confirmNewPassword,
                                 Principal principal,
                                 RedirectAttributes redirectAttributes) {
        String username = principal == null ? null : principal.getName();
        if (username == null) {
            return "redirect:/login";
        }

        // 1. Client-side check failed or was bypassed? Check again.
        if (!newPassword.equals(confirmNewPassword)) {
            redirectAttributes.addFlashAttribute("passwordError", "New passwords do not match.");
            return "redirect:/personal-details";
        }

        if (newPassword.length() < 8) {
            redirectAttributes.addFlashAttribute("passwordError", "New password must be at least 8 characters.");
            return "redirect:/personal-details";
        }

        // 2. Validate Current Password
        boolean success = service.changePassword(username, currentPassword, newPassword);

        if (success) {
            redirectAttributes.addFlashAttribute("passwordSuccess", "Password changed successfully.");
        } else {
            // This specific message targets the "current password is correct" requirement
            redirectAttributes.addFlashAttribute("passwordError", "The current password you entered is incorrect.");
        }

        return "redirect:/personal-details";
    }
}
