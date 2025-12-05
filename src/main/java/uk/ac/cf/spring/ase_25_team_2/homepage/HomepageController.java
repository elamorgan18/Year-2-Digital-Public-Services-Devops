package uk.ac.cf.spring.ase_25_team_2.homepage;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import uk.ac.cf.spring.ase_25_team_2.users.UserRepository;
import uk.ac.cf.spring.ase_25_team_2.teams.Team;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamService;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class HomepageController {

    private final UserRepository userRepository;
    private final TeamService teamService;

    public HomepageController(UserRepository userRepository, TeamService teamService) {
        this.userRepository = userRepository;
        this.teamService = teamService;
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
    public String adminHomepage(
            @RequestParam(value = "search", required = false) String search,
            @RequestParam(value = "role", required = false) String role,
            @RequestParam(value = "team", required = false) Long selectedTeamId,
            Model model) {

        List<User> allUsers = userRepository.findAll();
        allUsers.forEach(user -> {
            String authority = userRepository.findAuthorityByUsername(user.getUsername());
            user.setAuthority(authority);
        });

        List<User> usersToShow = allUsers;
        if (search != null && !search.trim().isEmpty()) {
            String term = search.trim().toLowerCase();
            usersToShow = allUsers.stream()
                    .filter(u -> (u.getFullName() != null && u.getFullName().toLowerCase().contains(term)) ||
                            (u.getUsername() != null && u.getUsername().toLowerCase().contains(term)))
                    .collect(Collectors.toList());
        }

        List<Team> teams = teamService.getAllTeams();
        model.addAttribute("teams", teams);
        model.addAttribute("selectedTeamId", selectedTeamId);

        if (selectedTeamId != null && selectedTeamId > 0) {

            List<User> teamMembers = teamService.getTeamMembers(selectedTeamId);

            List<Long> teamMemberIds = teamMembers.stream()
                    .map(User::getId)
                    .collect(Collectors.toList());

            usersToShow = usersToShow.stream()
                    .filter(u -> teamMemberIds.contains(u.getId()))
                    .collect(Collectors.toList());
        }

        if (role != null && !role.isEmpty()) {
            usersToShow = usersToShow.stream()
                    .filter(u -> u.getAuthority() != null && u.getAuthority().equals(role))
                    .collect(Collectors.toList());
        }

        model.addAttribute("users", usersToShow);
        model.addAttribute("search", search);

        List<User> managerCandidates = allUsers.stream()
                .filter(u -> "ROLE_MANAGER".equals(u.getAuthority()))
                .collect(Collectors.toList());
        model.addAttribute("managerCandidates", managerCandidates);

        long totalUsers = allUsers.size();
        long totalManagers = allUsers.stream()
                .filter(u -> "ROLE_MANAGER".equals(u.getAuthority()))
                .count();
        long totalAdmins = allUsers.stream()
                .filter(u -> "ROLE_ADMIN".equals(u.getAuthority()))
                .count();

        model.addAttribute("totalUsers", totalUsers);
        model.addAttribute("totalManagers", totalManagers);
        model.addAttribute("totalAdmins", totalAdmins);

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

        String displayRole = authority.replace("ROLE_", "").toLowerCase();
        displayRole = displayRole.substring(0, 1).toUpperCase() + displayRole.substring(1);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Updated role for " + username + " to " + displayRole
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
                "Promoted " + username + " to Admin"
        );

        return "redirect:/admin/homepage";
    }
}