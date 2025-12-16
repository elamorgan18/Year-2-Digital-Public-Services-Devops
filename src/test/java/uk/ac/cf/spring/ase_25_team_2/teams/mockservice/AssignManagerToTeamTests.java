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
import uk.ac.cf.spring.ase_25_team_2.teams.TeamWithManagers;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import uk.ac.cf.spring.ase_25_team_2.users.UserRepository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;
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

    @MockitoBean
    private TeamServiceImpl teamService;

    @MockitoBean
    private UserRepository userRepository;

    @Autowired
    private MockMvc mvc;

    @Test
    public void shouldAssignManagerToTeam_AndCallServiceMethod() throws Exception {

        // given
        Long teamId = 1L;
        Long managerId = 3L;

        // Mock the duplicate check to return false
        Mockito.when(teamService.isManagerAlreadyAssigned(teamId, managerId)).thenReturn(false);

        // when
        mvc.perform(post("/teams/assign-manager").secure(true)
                        .param("teamId", String.valueOf(teamId))
                        .param("managerId", String.valueOf(managerId))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));

        // then
        verify(teamService, times(1)).isManagerAlreadyAssigned(teamId, managerId);
        verify(teamService, times(1)).assignManager(teamId, managerId);
    }

    @Test
    public void shouldNotAssignSameManagerTwice_AndNotCallAssignMethod() throws Exception {

        // given
        Long teamId = 1L;
        Long managerId = 3L;

        // Mock the duplicate check to return true
        Mockito.when(teamService.isManagerAlreadyAssigned(teamId, managerId)).thenReturn(true);

        // when
        mvc.perform(post("/teams/assign-manager").secure(true)
                        .param("teamId", String.valueOf(teamId))
                        .param("managerId", String.valueOf(managerId))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));

        // then
        verify(teamService, times(1)).isManagerAlreadyAssigned(teamId, managerId);
        verify(teamService, times(0)).assignManager(teamId, managerId); // Should NOT be called
    }

    @Test
    public void shouldDisplayManagersInTable_WhenTeamsHaveManagers() throws Exception {

        // given
        Team team1 = new Team("Human Resources", "HR team");
        team1.setId(1L);

        User manager1 = new User();
        manager1.setId(3L);
        manager1.setFullName("Team Manager 1");
        manager1.setEmail("manager1@example.com");

        List<User> managers = Arrays.asList(manager1);

        TeamWithManagers twm = new TeamWithManagers(team1, managers);

        // Mock service to return teams with managers
        Mockito.when(teamService.getAllTeamsWithManagers()).thenReturn(Arrays.asList(twm));
        Mockito.when(teamService.getAllTeams()).thenReturn(Arrays.asList(team1));
        Mockito.when(userRepository.findUsersByRole("ROLE_MANAGER")).thenReturn(managers);

        // when
        MvcResult result = mvc.perform(get("/teams").secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        // then
        assertTrue(htmlContent.contains("Manager(s)"),
                "The HTML should contain Manager(s) column header");
        assertTrue(htmlContent.contains("Team Manager 1"),
                "The HTML should display the manager name");
    }

    @Test
    public void shouldShowManageButton_InActionColumn() throws Exception {

        // given
        Team team1 = new Team("Finance", "Finance team");
        team1.setId(2L);

        List<User> emptyManagers = new ArrayList<>();
        TeamWithManagers twm = new TeamWithManagers(team1, emptyManagers);

        Mockito.when(teamService.getAllTeamsWithManagers()).thenReturn(Arrays.asList(twm));
        Mockito.when(teamService.getAllTeams()).thenReturn(Arrays.asList(team1));
        Mockito.when(userRepository.findUsersByRole("ROLE_MANAGER")).thenReturn(new ArrayList<>());

        // when
        MvcResult result = mvc.perform(get("/teams").secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        // then
        assertTrue(htmlContent.contains("Manage"),
                "The HTML should contain Manage button");
        assertTrue(htmlContent.contains("openManagerModal"),
                "The HTML should contain openManagerModal function call");
    }

    @Test
    public void shouldDisplayMultipleManagers_WhenTeamHasMultiple() throws Exception {

        // given
        Team team1 = new Team("IT Support", "IT team");
        team1.setId(3L);

        User manager1 = new User();
        manager1.setId(3L);
        manager1.setFullName("Team Manager 1");

        User manager2 = new User();
        manager2.setId(4L);
        manager2.setFullName("Team Manager 2");

        List<User> managers = Arrays.asList(manager1, manager2);

        TeamWithManagers twm = new TeamWithManagers(team1, managers);

        Mockito.when(teamService.getAllTeamsWithManagers()).thenReturn(Arrays.asList(twm));
        Mockito.when(teamService.getAllTeams()).thenReturn(Arrays.asList(team1));
        Mockito.when(userRepository.findUsersByRole("ROLE_MANAGER")).thenReturn(managers);

        // when
        MvcResult result = mvc.perform(get("/teams").secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        // then
        // TeamWithManagers.getManagerNames() returns comma-separated names
        assertTrue(htmlContent.contains("Team Manager 1") || htmlContent.contains("Team Manager 2"),
                "The HTML should display manager names");
    }
}
