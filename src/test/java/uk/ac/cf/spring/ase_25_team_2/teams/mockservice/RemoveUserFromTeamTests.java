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
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "manager1", roles = "MANAGER")
public class RemoveUserFromTeamTests {

    @MockitoBean
    private TeamServiceImpl teamServiceImpl;

    @Autowired
    private MockMvc mvc;

    @Test
    public void testRemoveUserSuccessfullyAndVerifyPage() throws Exception {

        Long teamId = 1L;
        Long userIdToRemove = 20L;

        // create the Team
        Team mockTeam = new Team();
        mockTeam.setId(teamId);
        mockTeam.setTitle("Engineering Team");

        // create the User (Bob) who is currently in the team
        User userToRemove = new User();
        userToRemove.setId(userIdToRemove);
        userToRemove.setFullName("Bob To-Be-Removed");
        userToRemove.setEmail("bob@example.com");


        // allow security access (manager1 owns team 1)
        Mockito.when(teamServiceImpl.isManager(eq(teamId), anyString())).thenReturn(true);

        // setup generic page data
        Mockito.when(teamServiceImpl.getTeamById(teamId)).thenReturn(mockTeam);
        Mockito.when(teamServiceImpl.getAvailableUsers(teamId)).thenReturn(new ArrayList<>());


        mvc.perform(post("/teams/manage-my-teams/{teamId}/remove", teamId).secure(true)
                        .param("userId", String.valueOf(userIdToRemove))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams/manage-my-teams/" + teamId));

        // verify service method was called
        Mockito.verify(teamServiceImpl).removeMember(teamId, userIdToRemove);



        // when the controller asks for the list again, return an empty list
        List<User> emptyTeamList = new ArrayList<>();
        Mockito.when(teamServiceImpl.getTeamMembers(teamId)).thenReturn(emptyTeamList);


        MvcResult result = mvc.perform(get("/teams/manage-my-teams/{teamId}", teamId).secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        // verify Bob is not in the HTML anymore
        assertFalse(htmlContent.contains("Bob To-Be-Removed"),
                "The removed user should NOT appear in the HTML list");

        assertFalse(htmlContent.contains("bob@example.com"),
                "The removed user's email should NOT appear");
    }

    @Test
    public void testRemoveUserFailsForNonManager() throws Exception {
        Long teamId = 1L;
        Long userIdToRemove = 20L;

        // manager1 is not the manager of this team
        Mockito.when(teamServiceImpl.isManager(eq(teamId), anyString())).thenReturn(false);

        mvc.perform(post("/teams/manage-my-teams/{teamId}/remove", teamId).secure(true)
                        .param("userId", String.valueOf(userIdToRemove))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams/manage-my-teams/" + teamId));


        // ensure removeMember was never called because the security check failed
        Mockito.verify(teamServiceImpl, Mockito.never()).removeMember(anyLong(), anyLong());
    }
}