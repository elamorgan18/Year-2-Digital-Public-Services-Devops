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

    @GetMapping("/info-page")
    public String showInfoPage(Model model) {
        InfoPage latest = service.getLatest();
        if (latest != null) {
            model.addAttribute("name", latest.getName());
            model.addAttribute("email", latest.getEmail());
            model.addAttribute("phone", latest.getPhoneNumber());
        } else {
            model.addAttribute("name", "Placeholder Name");
            model.addAttribute("email", "placeholder@email.com");
            model.addAttribute("phone", "123-456-7890");
        }
        return "info-page/info";
    }

    @PostMapping("/info-page/submit")
    public String submitInfoPage(@RequestParam String name,
                                 @RequestParam String email,
                                 @RequestParam(required = false) String phone,
                                 Model model) {
        InfoPage info = new InfoPage(name, email, phone);
        boolean saved = service.save(info);
        if (!saved) {
            model.addAttribute("error", "Please provide name and email");
        }
        return "redirect:/info-page";
    }
}
