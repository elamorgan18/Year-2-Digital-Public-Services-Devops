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
public class RemoveUserFromTeamTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private TeamRepositoryImpl teamRepository;

    @Test
    public void shouldRemoveUserFromTeam() throws Exception {

        // given
        // Team 1 is "Human Resources".
        // User 6 is "User One".
        Long teamId = 1L;
        Long userIdToRemove = 6L;
        String userFullName = "User One";
        String userEmail = "user1@example.com";

        // ensure user is in the database for this team before we start
        List<User> initialMembers = teamRepository.findUsersByTeamId(teamId);
        boolean isCurrentlyMember = initialMembers.stream()
                .anyMatch(u -> u.getId().equals(userIdToRemove));

        if (!isCurrentlyMember) {
            throw new IllegalStateException("Test Data Error: User 6 MUST be in Team 1 at the start of this test for it to work.");
        }


        // when
        // The manager posts the request to remove user 6 from team 1
        mvc.perform(post("/teams/manage-my-teams/{teamId}/remove", teamId).secure(true)
                        .param("userId", String.valueOf(userIdToRemove))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams/manage-my-teams/" + teamId));


        // then - database check
        List<User> updatedMembers = teamRepository.findUsersByTeamId(teamId);

        boolean isStillMember = updatedMembers.stream()
                .anyMatch(u -> u.getId().equals(userIdToRemove));

        assertFalse(isStillMember, "The user should NO LONGER be present in the database 'team_users' table after removal.");


        // then - html check
        MvcResult result = mvc.perform(get("/teams/manage-my-teams/{teamId}", teamId).secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        // we will only check if the email is gone because user one html content will appear in the dropdown

        assertFalse(htmlContent.contains(userEmail),
                "The HTML page should NOT display the user's email anymore.");
    }
}