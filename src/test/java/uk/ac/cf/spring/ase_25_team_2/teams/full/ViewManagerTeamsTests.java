package uk.ac.cf.spring.ase_25_team_2.teams.full;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;
import uk.ac.cf.spring.ase_25_team_2.teams.Team;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamRepositoryImpl;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@Transactional
public class ViewManagerTeamsTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private TeamRepositoryImpl teamRepository;

    @Autowired
    private JdbcTemplate jdbc;

    /**
     * Helper to create a user and return their ID
     */
    private Long createTestUser(String username, String email) {
        String sql = "INSERT INTO users (username, password, full_name, email, telephone) VALUES (?, ?, ?, ?, ?)";
        jdbc.update(sql, username, "password", "Test User", email, "07123456789");
        // Return the new ID
        return jdbc.queryForObject("SELECT id FROM users WHERE username = ?", Long.class, username);
    }

    /**
     * Helper to create a team and link it to a manager manually
     */
    private void createTeamForManager(String title, String description, Long managerId) {
        // 1. Save the team using the existing repo method (only takes Team)
        Team team = new Team(title, description);
        teamRepository.save(team);

        // 2. Get the new Team's ID
        Long teamId = jdbc.queryForObject("SELECT id FROM teams WHERE title = ?", Long.class, title);

        // 3. Manually link them in the join table
        jdbc.update("INSERT INTO team_managers (team_id, user_id) VALUES (?, ?)", teamId, managerId);
    }


    @Test
    @WithMockUser(username = "manager1", roles = "MANAGER")
    public void givenExistingTeams_whenManagerViewsPage_thenOnlySeeAssignedTeams() throws Exception {

        // Given Users and Teams are created and linked manually

        // Create the managers
        Long manager1Id = createTestUser("manager1", "m1@test.com");
        Long otherManagerId = createTestUser("other_manager", "other@test.com");

        // Create teams and link them using our helper method
        createTeamForManager("My Managed Team", "Description A", manager1Id);
        createTeamForManager("Someone Elses Team", "Description B", otherManagerId);


        // When the manager requests the 'My Teams' page
        MvcResult result = mvc.perform(get("/teams/manage-my-teams").secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();


        // Then they see their team, but NOT the other team
        assertTrue(content.contains("My Managed Team"),
                "The page should verify that the manager sees their own team.");

        assertFalse(content.contains("Someone Elses Team"),
                "The page should verify that the manager DOES NOT see other teams.");
    }

    /**
     * Manager has no teams
     * Verifies the "Empty State" message appears.
     */
    @Test
    @WithMockUser(username = "manager_empty", roles = "MANAGER")
    public void givenManagerWithNoTeams_whenViewingPage_thenSeeEmptyStateMessage() throws Exception {
        // Given a manager exists but we do not create any teams for them
        createTestUser("manager_empty", "empty@test.com");

        // When they view the page
        MvcResult result = mvc.perform(get("/teams/manage-my-teams").secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // Then they see the specific "No teams" message
        assertTrue(content.contains("You are not the manager of any teams yet."),
                "Should display the empty state message when list is empty.");

        // and the table header should likely not be visible
        assertFalse(content.contains("<th>Team Name</th>"),
                "Should not display table headers when there is no data.");
    }

    /**
     * Shared Ownership
     * Verifies that if two managers manage the same team, they both see it.
     */
    @Test
    @WithMockUser(username = "manager_A", roles = "MANAGER")
    public void givenSharedTeam_whenManagerAViews_thenSeeTeam() throws Exception {
        // Given two managers and one shared team
        Long managerA = createTestUser("manager_A", "a@test.com");
        Long managerB = createTestUser("manager_B", "b@test.com");

        // Create team for A
        createTeamForManager("Shared Team", "Co-managed", managerA);

        // Link B to the same team
        Long teamId = jdbc.queryForObject("SELECT id FROM teams WHERE title = 'Shared Team'", Long.class);
        teamRepository.addUserToTeam(teamId, managerB);

        // When manager A logs in (handled by @WithMockUser) and looks
        MvcResult result = mvc.perform(get("/teams/manage-my-teams").secure(true))
                .andExpect(status().isOk())
                .andReturn();

        // Then manager A sees it
        assertTrue(result.getResponse().getContentAsString().contains("Shared Team"));
    }
}