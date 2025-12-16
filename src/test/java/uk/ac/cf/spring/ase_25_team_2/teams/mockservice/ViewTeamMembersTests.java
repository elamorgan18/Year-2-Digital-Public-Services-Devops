package uk.ac.cf.spring.ase_25_team_2.teams.mockservice;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.ase_25_team_2.teams.Team;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamServiceImpl;
import uk.ac.cf.spring.ase_25_team_2.users.User;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "manager1", roles = "MANAGER")
public class ViewTeamMembersTests {

    @MockitoBean
    private TeamServiceImpl teamServiceImpl;

    @Autowired
    private MockMvc mvc;

    // Helper method to keep the test clean
    private User createUser(Long id, String name, String email) {
        User user = new User();
        user.setId(id);
        user.setFullName(name);
        user.setEmail(email);
        user.setUsername(name.split(" ")[0].toLowerCase()); // simple username
        return user;
    }
    @Test
    public void testViewTeamMembersRetrievesAllUsers() throws Exception {
        Long teamId = 1L;

        Team mockTeam = new Team("Development Team", "Main dev team");
        mockTeam.setId(teamId);

        // Create 5 users to add to the team
        List<User> mockMembers = new ArrayList<>();

        mockMembers.add(createUser(1L, "Alice Alpha", "alice@test.com"));
        mockMembers.add(createUser(2L, "Bob Beta", "bob@test.com"));
        mockMembers.add(createUser(3L, "Charlie Gamma", "charlie@test.com"));
        mockMembers.add(createUser(4L, "David Delta", "david@test.com"));
        mockMembers.add(createUser(5L, "Eve Epsilon", "eve@test.com"));

        // Mock the Service Calls
        Mockito.when(teamServiceImpl.isManager(teamId, "manager1")).thenReturn(true);

        // Return the team details
        Mockito.when(teamServiceImpl.getTeamById(teamId)).thenReturn(mockTeam);

        // Return the list of 5 users when asked for team members
        Mockito.when(teamServiceImpl.getTeamMembers(teamId)).thenReturn(mockMembers);

        // Return empty list for available users (not focus of this test)
        Mockito.when(teamServiceImpl.getAvailableUsers(teamId)).thenReturn(new ArrayList<>());


        MvcResult result = mvc
                .perform(get("/teams/manage-my-teams/{id}", teamId).secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();


        // Verify the service was called
        Mockito.verify(teamServiceImpl).getTeamMembers(teamId);


        // Verify HTML Content contains all 5 users
        String content = result.getResponse().getContentAsString();

        // Check for Team Title
        assertTrue(content.contains("Development Team"));

        // Check for User 1
        assertTrue(content.contains("Alice Alpha"));
        assertTrue(content.contains("alice@test.com"));

        // Check for User 2
        assertTrue(content.contains("Bob Beta"));
        assertTrue(content.contains("bob@test.com"));

        // Check for User 3
        assertTrue(content.contains("Charlie Gamma"));
        assertTrue(content.contains("charlie@test.com"));

        // Check for User 4
        assertTrue(content.contains("David Delta"));
        assertTrue(content.contains("david@test.com"));

        // Check for User 5
        assertTrue(content.contains("Eve Epsilon"));
        assertTrue(content.contains("eve@test.com"));
    }


    @Test
    public void testViewTeamMembersDoesNotShowUsersNotInTeam() throws Exception {
        Long teamId = 1L;

        Team mockTeam = new Team("Exclusive Team", "Private group");
        mockTeam.setId(teamId);

        // Create a user who is in the team
        User member = createUser(1L, "Alice Insider", "alice@test.com");
        List<User> currentMembers = new ArrayList<>();
        currentMembers.add(member);

        // Define a user who is not in the team
        User outsider = createUser(2L, "Frank Outsider", "frank@test.com");

        // Mock the Service Calls
        Mockito.when(teamServiceImpl.isManager(teamId, "manager1")).thenReturn(true);
        Mockito.when(teamServiceImpl.getTeamById(teamId)).thenReturn(mockTeam);

        // We only return 'member' alice, we don't return 'outsider' frank
        Mockito.when(teamServiceImpl.getTeamMembers(teamId)).thenReturn(currentMembers);

        // Return empty available users to ensure Frank doesn't show up in the dropdown either
        Mockito.when(teamServiceImpl.getAvailableUsers(teamId)).thenReturn(new ArrayList<>());

        // Perform Request
        MvcResult result = mvc
                .perform(get("/teams/manage-my-teams/{id}", teamId).secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // Alice should be there
        assertTrue(content.contains("Alice Insider"),
                "The user belonging to the team SHOULD be visible");

        // Frank should not be there
        assertFalse(content.contains("Frank Outsider"),
                "A user NOT in the team, and NOT in the dropdown, should NOT appear on the page");

        assertFalse(content.contains("frank@test.com"),
                "The outsider's email should NOT be visible");
    }



}