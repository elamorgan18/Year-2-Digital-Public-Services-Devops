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
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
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

    @MockitoBean
    private TeamServiceImpl teamService;

    @MockitoBean
    private UserRepository userRepository;

    @Autowired
    private MockMvc mvc;

    @Test
    public void shouldRemoveManagerFromTeam_AndCallServiceMethod() throws Exception {

        // given
        Long teamId = 1L;
        Long managerId = 3L;

        // when
        mvc.perform(post("/teams/remove-manager").secure(true)
                        .param("teamId", String.valueOf(teamId))
                        .param("managerId", String.valueOf(managerId))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));

        // then
        verify(teamService, times(1)).removeManager(teamId, managerId);
    }

    @Test
    public void shouldCallRemoveManagerService_WhenRemovingManager() throws Exception {

        // given
        Long teamId = 2L;
        Long managerId = 4L;

        // when
        mvc.perform(post("/teams/remove-manager").secure(true)
                        .param("teamId", String.valueOf(teamId))
                        .param("managerId", String.valueOf(managerId))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));

        // then - verify service method was called
        verify(teamService, times(1)).removeManager(teamId, managerId);
    }

    @Test
    public void shouldShowNoneAssigned_WhenAllManagersRemoved() throws Exception {

        // given
        Team team = new Team("IT Support", "IT team");
        team.setId(3L);

        // Team has no managers after removal
        List<User> noManagers = new ArrayList<>();
        TeamWithManagers twm = new TeamWithManagers(team, noManagers);

        Mockito.when(teamService.getAllTeamsWithManagers()).thenReturn(Arrays.asList(twm));
        Mockito.when(teamService.getAllTeams()).thenReturn(Arrays.asList(team));
        Mockito.when(userRepository.findUsersByRole("ROLE_MANAGER")).thenReturn(new ArrayList<>());

        // when
        MvcResult result = mvc.perform(get("/teams").secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        // then
        assertTrue(htmlContent.contains("None assigned"),
                "The HTML should show 'None assigned' when no managers are present");
    }

    @Test
    public void shouldKeepOtherManagers_WhenOneRemoved() throws Exception {

        // given
        Team team = new Team("Operations", "Operations team");
        team.setId(5L);

        // After removing one manager, another remains
        User remainingManager = new User();
        remainingManager.setId(5L);
        remainingManager.setFullName("Team Manager 3");

        List<User> managers = Arrays.asList(remainingManager);
        TeamWithManagers twm = new TeamWithManagers(team, managers);

        Mockito.when(teamService.getAllTeamsWithManagers()).thenReturn(Arrays.asList(twm));
        Mockito.when(teamService.getAllTeams()).thenReturn(Arrays.asList(team));
        Mockito.when(userRepository.findUsersByRole("ROLE_MANAGER")).thenReturn(managers);

        // when
        MvcResult result = mvc.perform(get("/teams").secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        // then - remaining manager should still be displayed
        assertTrue(htmlContent.contains("Team Manager 3"),
                "The HTML should still display the remaining manager");
    }
}
