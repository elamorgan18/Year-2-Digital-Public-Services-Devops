package uk.ac.cf.spring.ase_25_team_2.teams.mockrepo;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamRepositoryImpl;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamServiceImpl;
import uk.ac.cf.spring.ase_25_team_2.users.User;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "manager1", roles = "MANAGER")
public class ViewTeamMembersTests {

    @Autowired
    private TeamServiceImpl teamService;

    @MockitoBean
    private TeamRepositoryImpl teamRepositoryImpl;

    // Helper method to keep the test clean
    private User createUser(Long id, String name, String email) {
        User user = new User();
        user.setId(id);
        user.setFullName(name);
        user.setEmail(email);
        user.setUsername(name.split(" ")[0].toLowerCase());
        return user;
    }

    @Test
    public void testGetTeamMembersRetrievesAllUsers() {
        Long teamId = 1L;

        // Create 5 specific users
        List<User> mockRepoUsers = new ArrayList<>();
        mockRepoUsers.add(createUser(1L, "Alice Alpha", "alice@test.com"));
        mockRepoUsers.add(createUser(2L, "Bob Beta", "bob@test.com"));
        mockRepoUsers.add(createUser(3L, "Charlie Gamma", "charlie@test.com"));
        mockRepoUsers.add(createUser(4L, "David Delta", "david@test.com"));
        mockRepoUsers.add(createUser(5L, "Eve Epsilon", "eve@test.com"));

        // Tell the repository to return these 5 users for Team 1
        Mockito.when(teamRepositoryImpl.findUsersByTeamId(teamId)).thenReturn(mockRepoUsers);

        List<User> serviceResult = teamService.getTeamMembers(teamId);

        // verify the service returns exactly what the repo gave it
        assertEquals(5, serviceResult.size(), "Service should return all 5 users");

        // verify specific data integrity
        assertEquals("Alice Alpha", serviceResult.get(0).getFullName());
        assertEquals("eve@test.com", serviceResult.get(4).getEmail());

        // Ensure the repo method was called with the correct ID
        Mockito.verify(teamRepositoryImpl).findUsersByTeamId(teamId);
    }

    @Test
    public void testGetTeamMembersDoesNotReturnOutsiders() {
        Long teamId = 1L;

        // Create a user who IS in the team
        User insider = createUser(1L, "Alice Insider", "alice@test.com");

        // Create a user who IS NOT in the team
        User outsider = createUser(99L, "Frank Outsider", "frank@test.com");

        List<User> mockRepoUsers = new ArrayList<>();
        mockRepoUsers.add(insider);

        // The repo returns only the insider
        Mockito.when(teamRepositoryImpl.findUsersByTeamId(teamId)).thenReturn(mockRepoUsers);


        List<User> serviceResult = teamService.getTeamMembers(teamId);

        // The list should contain Alice
        assertTrue(serviceResult.contains(insider), "The result should contain the user returned by the repo");

        // The list should NOT contain Frank
        assertFalse(serviceResult.contains(outsider), "The result should NOT contain users not returned by the repo");

        // Verify list size is exactly 1
        assertEquals(1, serviceResult.size());
    }
}