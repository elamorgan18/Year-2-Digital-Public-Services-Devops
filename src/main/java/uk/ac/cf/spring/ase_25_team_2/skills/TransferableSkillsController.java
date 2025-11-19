package uk.ac.cf.spring.ase_25_team_2.skills;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class TransferableSkillsController {

    private final TransferableSkillsService transferableSkillsService;

    public TransferableSkillsController(TransferableSkillsService service) {
        this.transferableSkillsService = service;
    }

    @GetMapping("/transferable-skills")
    public String transferableSkills(Model model) {
        List<TransferableSkills> skills = transferableSkillsService.getAllSkills();
        model.addAttribute("skills", skills);
        return "/skills/transferable-skills";
    }

}
