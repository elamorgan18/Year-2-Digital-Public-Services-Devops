package uk.ac.cf.spring.ase_25_team_2.results;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.AssessmentItemService; // Used for stats
import uk.ac.cf.spring.ase_25_team_2.skills.ScoredSkillDTO;
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkillsService;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import uk.ac.cf.spring.ase_25_team_2.users.UserService;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

@Controller
public class ResultsPageController {

    private final UserService userService;
    private final TransferableSkillsService transferableSkillsService;
    private final AssessmentItemService assessmentService;

    @Autowired
    public ResultsPageController(
            UserService userService,
            TransferableSkillsService transferableSkillsService,
            AssessmentItemService assessmentService) {
        this.userService = userService;
        this.transferableSkillsService = transferableSkillsService;
        this.assessmentService = assessmentService;
    }

    @GetMapping("/results")
    public String getResultsPage(Model model, Principal principal) {
        if (principal == null) return "redirect:/login";

        User user = userService.findByUsername(principal.getName());
        if (user == null) return "redirect:/login";

        // 1. Get Scored Skills
        List<ScoredSkillDTO> allSkills = transferableSkillsService.getScoredSkillsForUser(user.getId());
        List<ScoredSkillDTO> strengths = new ArrayList<>();
        List<ScoredSkillDTO> weaknesses = new ArrayList<>();

        for (ScoredSkillDTO skill : allSkills) {
            // UPDATED: Threshold set to 5 points
            if (skill.getScore() >= 5) {
                strengths.add(skill);
            } else {
                weaknesses.add(skill);
            }
        }

        // 2. Get Last Activity Stats
        String lastDate = assessmentService.getLastActivityDate(user.getId());
        int progress = assessmentService.getCompletionPercentage(user.getId());

        model.addAttribute("strengths", strengths);
        model.addAttribute("weaknesses", weaknesses);
        model.addAttribute("lastDate", lastDate);
        model.addAttribute("progress", progress);

        return "results/results";
    }
}
