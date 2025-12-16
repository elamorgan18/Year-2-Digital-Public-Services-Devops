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

import static org.junit.jupiter.api.Assertions.assertFalse;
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
public class RemoveManagerFromTeamTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private TeamRepositoryImpl teamRepository;

    @Test
    public void shouldRemoveManagerFromTeam_AndVerifyInDatabase() throws Exception {

        // given
        // Team 1 is "Human Resources" (has Manager 1 from data.sql)
        Long teamId = 1L;
        Long managerId = 3L; // Manager 1

        // Verify manager is currently assigned
        List<User> initialManagers = teamRepository.findManagersByTeamId(teamId);
        boolean isCurrentlyAssigned = initialManagers.stream()
                .anyMatch(m -> m.getId().equals(managerId));

        assertTrue(isCurrentlyAssigned, "Test Data Error: Manager 1 should be assigned to Team 1");

        // when
        // Admin removes Manager 1 from Team 1
        mvc.perform(post("/teams/remove-manager").secure(true)
                        .param("teamId", String.valueOf(teamId))
                        .param("managerId", String.valueOf(managerId))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));

        // then - database check
        List<User> updatedManagers = teamRepository.findManagersByTeamId(teamId);

        boolean isStillAssigned = updatedManagers.stream()
                .anyMatch(m -> m.getId().equals(managerId));

        assertFalse(isStillAssigned, "Manager should be removed from team in database");
    }

    @Test
    public void shouldShowUpdatedManagersAfterRemoval_InHTMLTable() throws Exception {

        // given
        // Team 2 is "Finance" (has Manager 1 from data.sql)
        Long teamId = 2L;
        Long managerId = 3L; // Manager 1
        String managerName = "Team Manager 1";

        // Verify initial state - manager is assigned
        List<User> initialManagers = teamRepository.findManagersByTeamId(teamId);
        boolean isInitiallyAssigned = initialManagers.stream()
                .anyMatch(m -> m.getId().equals(managerId));

        assertTrue(isInitiallyAssigned, "Test Data Error: Manager 1 should be assigned to Team 2");

        // when
        // Admin removes manager
        mvc.perform(post("/teams/remove-manager").secure(true)
                        .param("teamId", String.valueOf(teamId))
                        .param("managerId", String.valueOf(managerId))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));

        // then - html check
        MvcResult result = mvc.perform(get("/teams").secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        // The table should show "None assigned" or not show the manager name for this team
        // Check that Finance row exists
        assertTrue(htmlContent.contains("Finance"), "Finance team should be in the table");

        // After removal, the specific manager should not be shown for Team 2
        // We can verify this by checking the database has no managers
        List<User> finalManagers = teamRepository.findManagersByTeamId(teamId);
        if (finalManagers.isEmpty()) {
            assertTrue(htmlContent.contains("None assigned"),
                    "The HTML should show 'None assigned' when no managers are assigned");
        }
    }

    @Test
    public void shouldRemoveManagerAndVerifyNotInDatabase() throws Exception {

        // given
        // Team 3 is "IT Support" (has Manager 2 from data.sql)
        Long teamId = 3L;
        Long managerId = 4L; // Manager 2

        // Verify manager exists before removal
        List<User> beforeManagers = teamRepository.findManagersByTeamId(teamId);
        boolean existsBefore = beforeManagers.stream()
                .anyMatch(m -> m.getId().equals(managerId));

        assertTrue(existsBefore, "Manager should exist before removal");

        // when
        mvc.perform(post("/teams/remove-manager").secure(true)
                        .param("teamId", String.valueOf(teamId))
                        .param("managerId", String.valueOf(managerId))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));

        // then - verify manager is removed from database
        List<User> afterManagers = teamRepository.findManagersByTeamId(teamId);
        boolean existsAfter = afterManagers.stream()
                .anyMatch(m -> m.getId().equals(managerId));

        assertFalse(existsAfter, "Manager should be removed from database");
    }

    @Test
    public void shouldRemoveOneManagerButKeepOthers_WhenMultipleAssigned() throws Exception {

        // given
        // First assign two managers to Team 5
        Long teamId = 5L;
        Long firstManagerId = 3L; // Manager 1
        Long secondManagerId = 5L; // Manager 3 (already assigned from data.sql)

        // Assign first manager
        mvc.perform(post("/teams/assign-manager").secure(true)
                        .param("teamId", String.valueOf(teamId))
                        .param("managerId", String.valueOf(firstManagerId))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection());

        // Verify both are assigned
        List<User> beforeRemoval = teamRepository.findManagersByTeamId(teamId);
        assertTrue(beforeRemoval.stream().anyMatch(m -> m.getId().equals(firstManagerId)),
                "First manager should be assigned");
        assertTrue(beforeRemoval.stream().anyMatch(m -> m.getId().equals(secondManagerId)),
                "Second manager should be assigned");

        // when
        // Remove only the first manager
        mvc.perform(post("/teams/remove-manager").secure(true)
                        .param("teamId", String.valueOf(teamId))
                        .param("managerId", String.valueOf(firstManagerId))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));

        // then - database check
        List<User> afterRemoval = teamRepository.findManagersByTeamId(teamId);

        boolean firstManagerRemoved = afterRemoval.stream()
                .noneMatch(m -> m.getId().equals(firstManagerId));
        boolean secondManagerStays = afterRemoval.stream()
                .anyMatch(m -> m.getId().equals(secondManagerId));

        assertTrue(firstManagerRemoved, "First manager should be removed");
        assertTrue(secondManagerStays, "Second manager should remain assigned");
    }
}
