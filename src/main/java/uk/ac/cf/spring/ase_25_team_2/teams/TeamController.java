package uk.ac.cf.spring.ase_25_team_2.teams;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkillsService;
import uk.ac.cf.spring.ase_25_team_2.users.User;

import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/teams")
public class TeamController {

    private final TeamServiceImpl teamService;
    private final TransferableSkillsService skillsService;
    private final uk.ac.cf.spring.ase_25_team_2.users.UserRepository userRepository;

    public TeamController(TeamServiceImpl teamService,
                         TransferableSkillsService skillsService,
                         uk.ac.cf.spring.ase_25_team_2.users.UserRepository userRepository) {

        this.teamService = teamService;
        this.skillsService = skillsService;
        this.userRepository = userRepository;
    }

    /**
     * The default view which is view teams and create team
     */
    @GetMapping
    public String getTeamsPage(Model model) throws JsonProcessingException {
        // Load the list with managers
        List<TeamWithManagers> teamsWithManagers = teamService.getAllTeamsWithManagers();
        model.addAttribute("teamsWithManagers", teamsWithManagers);

        // Load all teams for dropdowns
        model.addAttribute("teams", teamService.getAllTeams());

        // Setup empty form for "Create"
        model.addAttribute("team", new Team());

        // Set mode flag
        model.addAttribute("editMode", false);

        // Load managers for assign manager dropdown
        model.addAttribute("managers", userRepository.findUsersByRole("ROLE_MANAGER"));

        // Create manager names map for table display
        Map<Long, String> teamManagerNames = new HashMap<>();
        for (TeamWithManagers twm : teamsWithManagers) {
            teamManagerNames.put(twm.getTeam().getId(), twm.getManagerNames());
        }
        model.addAttribute("teamManagerNames", teamManagerNames);

        // Prepare team manager data for JavaScript modal
        Map<Long, Map<String, Object>> teamManagerData = new HashMap<>();
        for (TeamWithManagers twm : teamsWithManagers) {
            Map<String, Object> data = new HashMap<>();
            data.put("title", twm.getTeam().getTitle());

            List<Map<String, Object>> managerList = twm.getManagers().stream()
                .map(m -> {
                    Map<String, Object> mgr = new HashMap<>();
                    mgr.put("id", m.getId());
                    mgr.put("fullName", m.getFullName());
                    mgr.put("email", m.getEmail());
                    return mgr;
                })
                .collect(Collectors.toList());

            data.put("managers", managerList);
            teamManagerData.put(twm.getTeam().getId(), data);
        }

        model.addAttribute("teamManagerDataJson", new ObjectMapper().writeValueAsString(teamManagerData));

        return "teams/team-management";
    }

    /**
     * edit view - populates the form with existing data.
     */
    @GetMapping("/edit/{id}")
    public String loadEditData(@PathVariable Long id, Model model) throws JsonProcessingException {
        // Load the list with managers (so the table is still there)
        List<TeamWithManagers> teamsWithManagers = teamService.getAllTeamsWithManagers();
        model.addAttribute("teamsWithManagers", teamsWithManagers);

        // Load all teams for dropdowns
        model.addAttribute("teams", teamService.getAllTeams());

        // Load the specific team to edit
        model.addAttribute("team", teamService.getTeamById(id));

        // Set mode flag to TRUE
        model.addAttribute("editMode", true);

        // Load managers for assign manager dropdown
        model.addAttribute("managers", userRepository.findUsersByRole("ROLE_MANAGER"));

        // Create manager names map for table display
        Map<Long, String> teamManagerNames = new HashMap<>();
        for (TeamWithManagers twm : teamsWithManagers) {
            teamManagerNames.put(twm.getTeam().getId(), twm.getManagerNames());
        }
        model.addAttribute("teamManagerNames", teamManagerNames);

        // Prepare team manager data for JavaScript modal
        Map<Long, Map<String, Object>> teamManagerData = new HashMap<>();
        for (TeamWithManagers twm : teamsWithManagers) {
            Map<String, Object> data = new HashMap<>();
            data.put("title", twm.getTeam().getTitle());

            List<Map<String, Object>> managerList = twm.getManagers().stream()
                .map(m -> {
                    Map<String, Object> mgr = new HashMap<>();
                    mgr.put("id", m.getId());
                    mgr.put("fullName", m.getFullName());
                    mgr.put("email", m.getEmail());
                    return mgr;
                })
                .collect(Collectors.toList());

            data.put("managers", managerList);
            teamManagerData.put(twm.getTeam().getId(), data);
        }

        model.addAttribute("teamManagerDataJson", new ObjectMapper().writeValueAsString(teamManagerData));

        return "teams/team-management";
    }

    /**
     * handle create
     */
    @PostMapping("/create")
    public String createTeam(@Valid @ModelAttribute("team") Team team,
                            BindingResult bindingResult,
                            Model model,
                            RedirectAttributes redirectAttributes) throws JsonProcessingException {

        // If validation errors, stay on page and show errors
        if (bindingResult.hasErrors()) {
            // Re-populate model with all required data for the page
            List<Team> teams = teamService.getAllTeams();
            model.addAttribute("teams", teams);

            // Load managers for the assign manager form
            List<User> managers = userRepository.findUsersByRole("ROLE_MANAGER");
            model.addAttribute("managers", managers);

            // Load teams with managers for display
            List<TeamWithManagers> teamsWithManagers = teamService.getAllTeamsWithManagers();
            model.addAttribute("teamsWithManagers", teamsWithManagers);

            // Build manager names map
            Map<Long, String> teamManagerNames = new HashMap<>();
            for (TeamWithManagers twm : teamsWithManagers) {
                teamManagerNames.put(twm.getTeam().getId(), twm.getManagerNames());
            }
            model.addAttribute("teamManagerNames", teamManagerNames);

            // Prepare team manager data for JavaScript modal
            Map<Long, Map<String, Object>> teamManagerData = new HashMap<>();
            for (TeamWithManagers twm : teamsWithManagers) {
                Map<String, Object> data = new HashMap<>();
                data.put("title", twm.getTeam().getTitle());

                List<Map<String, Object>> managerList = twm.getManagers().stream()
                    .map(m -> {
                        Map<String, Object> mgr = new HashMap<>();
                        mgr.put("id", m.getId());
                        mgr.put("fullName", m.getFullName());
                        mgr.put("email", m.getEmail());
                        return mgr;
                    })
                    .collect(Collectors.toList());

                data.put("managers", managerList);
                teamManagerData.put(twm.getTeam().getId(), data);
            }
            model.addAttribute("teamManagerDataJson", new ObjectMapper().writeValueAsString(teamManagerData));

            model.addAttribute("editMode", false);

            // Return to same page (status 200) with validation errors
            return "teams/team-management";
        }

        // If no errors, save team
        teamService.createTeam(team);
        redirectAttributes.addFlashAttribute("successMessage", "Team created successfully!");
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

    /**
     * List teams managed by the current user
     */
    @GetMapping("/manage-my-teams")
    public String manageMyTeams(Model model, Principal principal) {
        if (principal == null) return "redirect:/login";

        // Get teams for this manager
        model.addAttribute("myTeams", teamService.getTeamsByManager(principal.getName()));

        return "teams/my-team-list";
    }

//    /**
//     * View members of a specific team
//     */
//    @GetMapping("/manage-my-teams/{id}")
//    public String viewTeamMembers(@PathVariable Long id, Model model, Principal principal) {
//        if (principal == null) return "redirect:/login";
//
//        // Check if logged-in user manages this team
//        if (!teamService.isManager(id, principal.getName())) {
//            return "redirect:/teams/manage-my-teams?error=access_denied";
//        }
//
//        Team team = teamService.getTeamById(id);
//        model.addAttribute("team", team);
//        model.addAttribute("currentMembers", teamService.getTeamMembers(id));
//        model.addAttribute("availableUsers", teamService.getAvailableUsers(id));
//
//        // load the team skill profile in to the model
//        model.addAttribute("teamSkills", skillsService.getTeamSkillProfile(id));
//
//        return "teams/manage-team-members";
//    }

    /**
     * View members of a specific team
     */
    @GetMapping("/manage-my-teams/{id}")
    public String viewTeamMembers(@PathVariable Long id,
                                  @RequestParam(value = "skillFilter", required = false) String skillFilter,
                                  Model model,
                                  Principal principal) {

        // 1. Security Check
        if (principal == null) return "redirect:/login";

        // 2. Check if logged-in user manages this team
        if (!teamService.isManager(id, principal.getName())) {
            return "redirect:/teams/manage-my-teams?error=access_denied";
        }

        // 3. Load Team Data and Current Members
        Team team = teamService.getTeamById(id);
        model.addAttribute("team", team);
        model.addAttribute("currentMembers", teamService.getTeamMembers(id));

        // 4. Load Team Skills Profile (for the visual analysis tables)
        model.addAttribute("teamSkills", skillsService.getTeamSkillProfile(id));

        // 5. Load Available Users (Filter Logic)
        if (skillFilter != null && !skillFilter.isBlank()) {
            // Case A: Filter is active - Find users not in team who HAVE the skill (5+ points)
            model.addAttribute("availableUsers", teamService.getAvailableUsersBySkill(id, skillFilter));
            model.addAttribute("currentFilter", skillFilter);
        } else {
            // Case B: No filter - Load all users not in the team
            model.addAttribute("availableUsers", teamService.getAvailableUsers(id));
            model.addAttribute("currentFilter", ""); // Empty string to avoid null checks in Thymeleaf
        }

        return "teams/manage-team-members";
    }

    /**
     * Add user to team
     */
    @PostMapping("/manage-my-teams/{teamId}/add")
    public String addMember(@PathVariable Long teamId,
                            @RequestParam(value = "userId", required = false) Long userId,
                            Principal principal) {

        try {
            // Check security permissions
            if (principal != null && teamService.isManager(teamId, principal.getName())) {
                // Call service (Service now handles the null check)
                teamService.addMember(teamId, userId);
            }
        } catch (IllegalArgumentException e) {
            // Catch the service error and redirect with the error flag
            return "redirect:/teams/manage-my-teams/" + teamId + "?error=no_user_selected";
        }

        return "redirect:/teams/manage-my-teams/" + teamId;
    }

    /**
     * Remove user from team
     */
    @PostMapping("/manage-my-teams/{teamId}/remove")
    public String removeMember(@PathVariable Long teamId, @RequestParam Long userId, Principal principal) {
        if (teamService.isManager(teamId, principal.getName())) {
            teamService.removeMember(teamId, userId);
        }
        return "redirect:/teams/manage-my-teams/" + teamId;
    }

    /**
     * Assign manager to team
     */
    @PostMapping("/assign-manager")
    public String assignManager(@RequestParam Long teamId,
                               @RequestParam Long managerId,
                               org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes) {

        if (teamService.isManagerAlreadyAssigned(teamId, managerId)) {
            redirectAttributes.addFlashAttribute("errorMessage", "This manager is already assigned to this team");
            return "redirect:/teams";
        }

        teamService.assignManager(teamId, managerId);
        redirectAttributes.addFlashAttribute("successMessage", "Manager assigned successfully!");
        return "redirect:/teams";
    }

    /**
     * Remove manager from team
     */
    @PostMapping("/remove-manager")
    public String removeManager(@RequestParam Long teamId,
                               @RequestParam Long managerId,
                               org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes) {

        teamService.removeManager(teamId, managerId);
        redirectAttributes.addFlashAttribute("successMessage", "Manager removed from team successfully!");
        return "redirect:/teams";
    }
}