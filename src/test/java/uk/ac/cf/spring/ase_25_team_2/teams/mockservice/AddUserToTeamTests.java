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

import static org.junit.jupiter.api.Assertions.assertTrue;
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
public class AddUserToTeamTests {

    @MockitoBean
    private TeamServiceImpl teamServiceImpl;

    @Autowired
    private MockMvc mvc;

    @Test
    public void testAddUserAndVerifyContentOnPage() throws Exception {

        Long teamId = 1L;
        Long newUserId = 55L;

        // create the Team
        Team mockTeam = new Team();
        mockTeam.setId(teamId);
        mockTeam.setTitle("Growth Team");
        mockTeam.setDescription("A team that is growing");

        // create the User that will be added
        User newUser = new User();
        newUser.setId(newUserId);
        newUser.setFullName("Samantha New-Hire");
        newUser.setEmail("samantha@example.com");
        newUser.setUsername("samantha");

        // create the list that the Service will return after the add
        List<User> updatedTeamMembers = new ArrayList<>();
        updatedTeamMembers.add(newUser);


        // allow access
        Mockito.when(teamServiceImpl.isManager(eq(teamId), anyString())).thenReturn(true);
        // return the team info
        Mockito.when(teamServiceImpl.getTeamById(teamId)).thenReturn(mockTeam);
        // initially, ensure available users list is empty so it doesn't clutter the test
        Mockito.when(teamServiceImpl.getAvailableUsers(teamId)).thenReturn(new ArrayList<>());



        // simulate clicking the "Add" button
        mvc.perform(post("/teams/manage-my-teams/{teamId}/add", teamId).secure(true)
                        .param("userId", String.valueOf(newUserId))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams/manage-my-teams/" + teamId));

        // verify the service 'add' method was actually called
        Mockito.verify(teamServiceImpl).addMember(teamId, newUserId);


        Mockito.when(teamServiceImpl.getTeamMembers(teamId)).thenReturn(updatedTeamMembers);


        // follow the redirect to view the page
        MvcResult result = mvc.perform(get("/teams/manage-my-teams/{teamId}", teamId).secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();


        // check that the new user's details
        assertTrue(htmlContent.contains("Samantha New-Hire"),
                "The new user's name should appear on the page");

        assertTrue(htmlContent.contains("samantha@example.com"),
                "The new user's email should appear on the page");
    }


    @Test
    public void testAddUserFailsWithNoSelectionAndShowsErrorMessage() throws Exception {
        Long teamId = 1L;

        // setup a dummy team so the page renders correctly during the GET request
        Team mockTeam = new Team();
        mockTeam.setId(teamId);
        mockTeam.setTitle("Existing Team");
        mockTeam.setDescription("Description");

        // ensure we get past the security check
        Mockito.when(teamServiceImpl.isManager(eq(teamId), anyString())).thenReturn(true);

        // mock the service to throw an exception when userId is null
        Mockito.doThrow(new IllegalArgumentException("User ID is required"))
                .when(teamServiceImpl).addMember(teamId, null);

        // mock data for the page loads
        Mockito.when(teamServiceImpl.getTeamById(teamId)).thenReturn(mockTeam);
        Mockito.when(teamServiceImpl.getTeamMembers(teamId)).thenReturn(new ArrayList<>());
        Mockito.when(teamServiceImpl.getAvailableUsers(teamId)).thenReturn(new ArrayList<>());


        // not providing the 'userId' parameter
        mvc.perform(post("/teams/manage-my-teams/{teamId}/add", teamId).secure(true)
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams/manage-my-teams/" + teamId + "?error=no_user_selected"));


        // perform the get on the specific URL with the error parameter
        // this simulates the browser following the redirect
        MvcResult result = mvc.perform(get("/teams/manage-my-teams/{teamId}", teamId).secure(true)
                        .param("error", "no_user_selected"))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        // verify the specific error message
        assertTrue(htmlContent.contains("Please select a user from the list"),
                "The error message 'Please select a user from the list' should be visible on the page");

        // verify the error styling class is present to ensure it's the right element
        assertTrue(htmlContent.contains("class=\"error-message\""),
                "The error message container should have the error-message class");
    }
}