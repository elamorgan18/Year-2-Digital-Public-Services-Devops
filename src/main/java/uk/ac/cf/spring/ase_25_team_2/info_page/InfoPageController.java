package uk.ac.cf.spring.ase_25_team_2.info_page;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class InfoPageController {

    private final InfoPageService service;

    public InfoPageController(InfoPageService service) {
        this.service = service;
    }

    @GetMapping("/personal-details")
    public String showInfoPage(Model model) {
        InfoPage latest = service.getLatest();
        if (latest != null) {
            model.addAttribute("name", latest.getName());
            model.addAttribute("email", latest.getEmail());
            model.addAttribute("phone", latest.getPhoneNumber());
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
                                 Model model) {
        String trimmedName = name == null ? "" : name.trim();
        String trimmedEmail = email == null ? "" : email.trim();
        String trimmedPhone = phone == null ? "" : phone.trim();

        InfoPage info = new InfoPage(trimmedName, trimmedEmail, trimmedPhone);
        boolean saved = service.save(info);
        if (!saved) {
            model.addAttribute("error", "Please provide valid Name, Email and UK phone number");
            model.addAttribute("name", trimmedName);
            model.addAttribute("email", trimmedEmail);
            model.addAttribute("phone", trimmedPhone);
            return "info-page/info";
        }
        return "redirect:/personal-details";
    }
}
