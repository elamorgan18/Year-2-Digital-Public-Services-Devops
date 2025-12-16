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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
// using 'teammanager1' because in the data.sql, they are the manager of Team 1
@WithMockUser(username = "teammanager1", roles = "MANAGER")
public class AddUserToTeamTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private TeamRepositoryImpl teamRepository;

    @Test
    public void shouldDisplayAddedUserToTeam() throws Exception {

        // given
        // Team 1 is "Human Resources".
        // User 8 is "User Three" (currently in Finance/Team 2, but not Team 1).
        Long teamId = 1L;
        Long userIdToAdd = 8L;
        String userFullName = "User Three";
        String userEmail = "user3@example.com";

        // ensure user is not in the database for this team yet
        List<User> initialMembers = teamRepository.findUsersByTeamId(teamId);
        boolean isAlreadyMember = initialMembers.stream()
                .anyMatch(u -> u.getId().equals(userIdToAdd));

        if(isAlreadyMember) {
            throw new IllegalStateException("Test Data Error: User 8 should not be in Team 1 at the start of this test.");
        }


        // when
        // the manager posts the request to add user 8 to team 1
        mvc.perform(post("/teams/manage-my-teams/{teamId}/add", teamId).secure(true)
                        .param("userId", String.valueOf(userIdToAdd))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams/manage-my-teams/" + teamId));


        // then - database check
        List<User> updatedMembers = teamRepository.findUsersByTeamId(teamId);

        boolean isNowMember = updatedMembers.stream()
                .anyMatch(u -> u.getId().equals(userIdToAdd));

        assertTrue(isNowMember, "The user should be present in the database 'team_users' table after adding.");


        // then - html check
        MvcResult result = mvc.perform(get("/teams/manage-my-teams/{teamId}", teamId).secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        assertTrue(htmlContent.contains(userFullName),
                "The HTML page should now display 'User Three' in the list.");

        assertTrue(htmlContent.contains(userEmail),
                "The HTML page should display the user's email.");
    }

    @Test
    public void shouldNotDisplayInvalidUserAddedToTeam() throws Exception {
        // given
        Long teamId = 1L;

        // Record the initial state of the database
        List<User> initialMembers = teamRepository.findUsersByTeamId(teamId);
        int initialSize = initialMembers.size();

        // when
        // the manager clicks "Add" but did not select a user (userId param is missing)
        mvc.perform(post("/teams/manage-my-teams/{teamId}/add", teamId).secure(true)
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams/manage-my-teams/" + teamId + "?error=no_user_selected"));

        // then - database check
        List<User> finalMembers = teamRepository.findUsersByTeamId(teamId);
        assertEquals(initialSize, finalMembers.size(),
                "The number of team members should remain unchanged because the add failed.");

        // then - html check
        // Verify the specific error message appears on the page
        MvcResult result = mvc.perform(get("/teams/manage-my-teams/{teamId}", teamId).secure(true)
                        .param("error", "no_user_selected"))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        // Check for the error text
        assertTrue(htmlContent.contains("Please select a user from the list"),
                "The HTML should display the specific error message telling the user to make a selection.");

        assertTrue(htmlContent.contains("error-message"),
                "The HTML should contain the error css class.");
    }
}