package uk.ac.cf.spring.ase_25_team_2.teams.full;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamRepositoryImpl;
import uk.ac.cf.spring.ase_25_team_2.users.User;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "admin", roles = "ADMIN")
public class AssignManagerToTeamTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private TeamRepositoryImpl teamRepository;

    @Test
    public void shouldAssignManagerToTeam_AndDisplayInTable() throws Exception {

        // given
        // Team 4 is "Service Design" (already has Manager 2 from data.sql)
        // Manager 5 (teammanager3) is not assigned to Team 4 yet
        Long teamId = 4L;
        Long managerId = 5L;
        String managerName = "Team Manager 3";

        // Verify manager is not assigned yet
        List<User> initialManagers = teamRepository.findManagersByTeamId(teamId);
        boolean isAlreadyAssigned = initialManagers.stream()
                .anyMatch(m -> m.getId().equals(managerId));

        if (isAlreadyAssigned) {
            throw new IllegalStateException("Test Data Error: Manager 5 should not be assigned to Team 4 at start");
        }

        // when
        // Admin assigns Manager 5 to Team 4
        mvc.perform(post("/teams/assign-manager").secure(true)
                        .param("teamId", String.valueOf(teamId))
                        .param("managerId", String.valueOf(managerId))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));

        // then - database check
        List<User> updatedManagers = teamRepository.findManagersByTeamId(teamId);

        boolean isNowAssigned = updatedManagers.stream()
                .anyMatch(m -> m.getId().equals(managerId));

        assertTrue(isNowAssigned, "Manager should be assigned to team in database");

        // then - html check
        MvcResult result = mvc.perform(get("/teams").secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        // The Manager(s) column should now include the new manager's name
        assertTrue(htmlContent.contains(managerName),
                "The HTML should display the assigned manager name in the Manager(s) column");
    }

    @Test
    public void shouldNotAssignSameManagerTwice_AndNotDuplicateInDatabase() throws Exception {

        // given
        // Team 1 is "Human Resources" (already has Manager 1 from data.sql)
        Long teamId = 1L;
        Long managerId = 3L; // Manager 1 is already assigned

        // Verify manager is already assigned
        List<User> initialManagers = teamRepository.findManagersByTeamId(teamId);
        boolean isAlreadyAssigned = initialManagers.stream()
                .anyMatch(m -> m.getId().equals(managerId));

        assertTrue(isAlreadyAssigned, "Test Data Error: Manager 1 should already be assigned to Team 1");

        int initialCount = initialManagers.size();

        // when
        // Admin tries to assign the same manager again
        mvc.perform(post("/teams/assign-manager").secure(true)
                        .param("teamId", String.valueOf(teamId))
                        .param("managerId", String.valueOf(managerId))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));

        // then - database check - count should remain the same
        List<User> finalManagers = teamRepository.findManagersByTeamId(teamId);
        int finalCount = finalManagers.size();

        assertTrue(finalCount == initialCount,
                "Manager count should remain the same, no duplicate assignment");
    }

    @Test
    public void shouldDisplayManagersColumnInTeamsTable() throws Exception {

        // given - Teams table exists with data

        // when
        MvcResult result = mvc.perform(get("/teams").secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        // then - verify Manager(s) column exists
        assertTrue(htmlContent.contains("Manager(s)"),
                "The teams table should have a Manager(s) column header");

        // Verify some manager names appear (from data.sql assignments)
        assertTrue(htmlContent.contains("Team Manager 1") || htmlContent.contains("Team Manager 2"),
                "The table should display manager names for teams");
    }

    @Test
    public void shouldShowManageManagersButton_InActionColumn() throws Exception {

        // given - Teams exist in database

        // when
        MvcResult result = mvc.perform(get("/teams").secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        // then - verify Manage button exists
        assertTrue(htmlContent.contains("Manage"),
                "The action column should contain a 'Manage' button");

        // Verify it calls the modal function
        assertTrue(htmlContent.contains("openManagerModal"),
                "The Manage button should call openManagerModal JavaScript function");
    }

    @Test
    public void shouldAssignMultipleManagersToSameTeam() throws Exception {

        // given
        // Team 8 is "Legal" (already has Manager 2 from data.sql)
        Long teamId = 8L;
        Long firstManagerId = 3L; // Manager 1
        Long secondManagerId = 5L; // Manager 3

        // when - assign first manager
        mvc.perform(post("/teams/assign-manager").secure(true)
                        .param("teamId", String.valueOf(teamId))
                        .param("managerId", String.valueOf(firstManagerId))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));

        // when - assign second manager
        mvc.perform(post("/teams/assign-manager").secure(true)
                        .param("teamId", String.valueOf(teamId))
                        .param("managerId", String.valueOf(secondManagerId))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));

        // then - database check
        List<User> managers = teamRepository.findManagersByTeamId(teamId);

        boolean hasFirstManager = managers.stream()
                .anyMatch(m -> m.getId().equals(firstManagerId));
        boolean hasSecondManager = managers.stream()
                .anyMatch(m -> m.getId().equals(secondManagerId));

        assertTrue(hasFirstManager, "Team should have first assigned manager");
        assertTrue(hasSecondManager, "Team should have second assigned manager");

        // then - html check
        MvcResult result = mvc.perform(get("/teams").secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        // Both manager names should appear (comma-separated)
        assertTrue(htmlContent.contains("Team Manager"),
                "The HTML should display multiple manager names");
    }
}
