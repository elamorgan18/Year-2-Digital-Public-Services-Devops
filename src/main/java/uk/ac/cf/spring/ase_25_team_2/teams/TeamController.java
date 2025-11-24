//package uk.ac.cf.spring.ase_25_team_2.teams;
//
//import jakarta.validation.Valid;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.validation.BindingResult;
//import org.springframework.web.bind.annotation.*;
//
//@Controller
//@RequestMapping("/teams")
//public class TeamController {
//
//    private final TeamServiceImpl teamService;
//
//    public TeamController(TeamServiceImpl teamService) {
//        this.teamService = teamService;
//    }
//
//
//    @GetMapping
//    public String getTeamsPage(Model model) {
//        // get the list for the table
//        model.addAttribute("teams", teamService.getAllTeams());
//        // create a new empty object for the form
//        model.addAttribute("team", new Team());
//
//        return "teams/team-management";
//    }
//
//
//    @PostMapping
//    public String createTeam(@Valid @ModelAttribute Team team, BindingResult bindingResult, Model model) {
//        if (bindingResult.hasErrors()) {
//            model.addAttribute("teams", teamService.getAllTeams());
//
//            return "teams/team-management";
//        }
//
//        teamService.createTeam(team);
//        return "redirect:/teams";
//    }
//
//    /**
//     * Handle Delete
//     */
//    @PostMapping("/delete/{id}")
//    public String deleteTeam(@PathVariable Long id) {
//        teamService.deleteTeam(id);
//        return "redirect:/teams";
//    }
//}

package uk.ac.cf.spring.ase_25_team_2.teams;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/teams")
public class TeamController {

    private final TeamServiceImpl teamService;

    public TeamController(TeamServiceImpl teamService) {
        this.teamService = teamService;
    }

    /**
     * The default view which is view teams and create team
     */
    @GetMapping
    public String getTeamsPage(Model model) {
        // 1. Load the list
        model.addAttribute("teams", teamService.getAllTeams());
        // 2. Setup empty form for "Create"
        model.addAttribute("team", new Team());
        // 3. Set mode flag
        model.addAttribute("editMode", false);

        return "teams/team-management";
    }

    /**
     * edit view - populates the form with existing data.
     */
    @GetMapping("/edit/{id}")
    public String loadEditData(@PathVariable Long id, Model model) {
        // 1. Load the list (so the table is still there)
        model.addAttribute("teams", teamService.getAllTeams());
        // 2. Load the specific team to edit
        model.addAttribute("team", teamService.getTeamById(id));
        // 3. Set mode flag to TRUE
        model.addAttribute("editMode", true);

        return "teams/team-management";
    }

    /**
     * handle create
     */
    @PostMapping("/create")
    public String createTeam(@Valid @ModelAttribute Team team, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("teams", teamService.getAllTeams());
            model.addAttribute("editMode", false);
            return "teams/team-management";
        }
        teamService.createTeam(team);
        return "redirect:/teams";
    }

    /**
     * handle update
     */
    @PostMapping("/update")
    public String updateTeam(@Valid @ModelAttribute Team team, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("teams", teamService.getAllTeams());
            model.addAttribute("editMode", true); // Ensure we stay in edit mode on error
            return "teams/team-management";
        }
        teamService.updateTeam(team);
        return "redirect:/teams";
    }

    /**
     * delete a team
     */
    @PostMapping("/delete/{id}")
    public String deleteTeam(@PathVariable Long id) {
        teamService.deleteTeam(id);
        return "redirect:/teams";
    }
}