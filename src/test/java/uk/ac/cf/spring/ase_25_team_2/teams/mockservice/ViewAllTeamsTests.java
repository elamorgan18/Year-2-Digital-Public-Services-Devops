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

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "admin", roles = "ADMIN")
public class ViewAllTeamsTests {

    @MockitoBean
    private TeamServiceImpl teamServiceImpl;

    @Autowired
    private MockMvc mvc;

    @Test
    public void testViewAllTeams() throws Exception {

        List<Team> mockTeams = new ArrayList<>();
        mockTeams.add(new Team("Team 1", "This is team 1 description"));
        mockTeams.add(new Team("Team 2", "This is team 2 description"));
        mockTeams.add(new Team("Team 3", "This is team 3 description"));
        mockTeams.add(new Team("Team 4", "This is team 4 description"));
        mockTeams.add(new Team("Team 5", "This is team 5 description"));

        Mockito.when(teamServiceImpl.getAllTeams()).thenReturn(mockTeams);

        MvcResult result = mvc
                .perform(get("/teams").secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        Mockito.verify(teamServiceImpl).getAllTeams();

        String content = result.getResponse().getContentAsString();

        assertTrue(content.contains("Team 1"));
        assertTrue(content.contains("Team 2"));
        assertTrue(content.contains("Team 3"));
        assertTrue(content.contains("Team 4"));
        assertTrue(content.contains("Team 5"));

        assertTrue(content.contains("This is team 1 description"));
        assertTrue(content.contains("This is team 2 description"));
        assertTrue(content.contains("This is team 3 description"));
        assertTrue(content.contains("This is team 4 description"));
        assertTrue(content.contains("This is team 5 description"));

    }
}
