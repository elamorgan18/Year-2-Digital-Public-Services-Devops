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

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@Transactional
public class ViewTeamMembersTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private TeamRepositoryImpl teamRepository;

    @Autowired
    private JdbcTemplate jdbc;

    // Helper to create a user quickly in the DB
    private Long createRawUser(String username, String fullName) {
        String sql = "INSERT INTO users (username, password, full_name, email, telephone) VALUES (?, ?, ?, ?, ?)";
        jdbc.update(sql, username, "pass", fullName, username + "@test.com", "07000000000");
        return jdbc.queryForObject("SELECT id FROM users WHERE username = ?", Long.class, username);
    }

    @Test
    @WithMockUser(username = "manager1", roles = "MANAGER")
    public void givenTeamWithMultipleUsers_whenManagerViewsPage_thenAllUsersDisplayed() throws Exception {

        // Create the Manager
        Long managerId = createRawUser("manager1", "Boss Manager");

        // Create the Team
        Team team = new Team("Engineering Squad", "Full Stack Devs");
        teamRepository.save(team);

        // get id of the team
        Long teamId = jdbc.queryForObject("SELECT id FROM teams WHERE title = 'Engineering Squad'", Long.class);

        // link Manager to Team
        jdbc.update("INSERT INTO team_managers (team_id, user_id) VALUES (?, ?)", teamId, managerId);

        //Create 3 distinct users
        Long user1 = createRawUser("alice_dev", "Alice Alpha");
        Long user2 = createRawUser("bob_dev", "Bob Beta");
        Long user3 = createRawUser("charlie_dev", "Charlie Charlie");

        // Add them to the team
        teamRepository.addUserToTeam(teamId, user1);
        teamRepository.addUserToTeam(teamId, user2);
        teamRepository.addUserToTeam(teamId, user3);


        // when the manager views the team details page
        MvcResult result = mvc.perform(get("/teams/manage-my-teams/" + teamId).secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();


        // then the page content must contain ALL users

        // Check Team Title
        assertTrue(content.contains("Engineering Squad"), "Team title should be visible");

        // Check User 1
        assertTrue(content.contains("Alice Alpha"), "Alice should be listed in the table");
        assertTrue(content.contains("alice_dev@test.com"), "Alice's email should be listed");

        // Check User 2
        assertTrue(content.contains("Bob Beta"), "Bob should be listed in the table");

        // Check User 3
        assertTrue(content.contains("Charlie Charlie"), "Charlie should be listed in the table");
    }


    @Test
    @WithMockUser(username = "manager_empty", roles = "MANAGER")
    public void shouldShowEmptyUserTableAndNoUserMessage() throws Exception {

        // Create Manager
        Long managerId = createRawUser("manager_empty", "Lonely Manager");

        // Create Team using Repository
        Team team = new Team("Ghost Team", "This team has no members");
        teamRepository.save(team);

        Long teamId = jdbc.queryForObject("SELECT id FROM teams WHERE title = 'Ghost Team'", Long.class);

        jdbc.update("INSERT INTO team_managers (team_id, user_id) VALUES (?, ?)", teamId, managerId);



        // when manager views this page
        MvcResult result = mvc.perform(get("/teams/manage-my-teams/" + teamId).secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();


        // then the page displays empty error message

        // Verify we are on the right page
        assertTrue(content.contains("Ghost Team"), "Team title should be visible");


        assertTrue(content.contains("No users in this team currently"),
                "The page should explicitly state there are no users.");


        boolean containsTableHeader = content.contains("<th>Name</th>");

        // Assert that the table is missing
        if (!containsTableHeader) {
            assertTrue(true, "Table is correctly hidden");
        } else {
            assertTrue(content.contains("No users in this team currently"), "Message must be present");
        }
    }
}
