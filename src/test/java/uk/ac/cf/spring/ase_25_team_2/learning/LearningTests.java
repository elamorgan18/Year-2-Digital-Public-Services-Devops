package uk.ac.cf.spring.ase_25_team_2.learning;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import uk.ac.cf.spring.ase_25_team_2.users.User;
import uk.ac.cf.spring.ase_25_team_2.results.OutcomeScoreDTO;
import uk.ac.cf.spring.ase_25_team_2.outcome.Outcome;

import java.util.List;
import java.util.Map;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class LearningTests {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private LearningService learningService;

    @MockitoBean
    private LearningOutcomeScoringService scoringService;

    @MockitoBean
    private uk.ac.cf.spring.ase_25_team_2.users.UserService userService;

    @Test
    @WithMockUser(username = "testUser", authorities = "ROLE_USER")
    void learningPageShowsVisibleOutcomes() throws Exception {

        User mockUser = new User();
        mockUser.setUsername("testUser");

        OutcomeScoreDTO weakOutcome = new OutcomeScoreDTO(
                "Designing Content",
                2,
                "text-danger",
                "Low Confidence",
                true
        );

        when(userService.findByUsername("testUser")).thenReturn(mockUser);
        when(scoringService.getScoresForUser(mockUser)).thenReturn(List.of(weakOutcome));
        when(learningService.getAllResourcesByOutcome()).thenReturn(Map.of(
                "Designing Content",
                List.of(new Resource("Test Resource", "https://example.com"))
        ));

        Outcome outcome = new Outcome();
        outcome.setId(1L);
        outcome.setTitle("Designing Content");
        outcome.setDescription("Description here");

        when(learningService.getAllOutcomes()).thenReturn(List.of(outcome));

        mvc.perform(get("/learning").secure(true))
                .andExpect(status().isOk())
                .andExpect(view().name("learning/learning"))
                .andExpect(model().attributeExists("visibleOutcomes"))
                .andExpect(model().attributeExists("resourcesByOutcome"))
                .andExpect(model().attributeExists("descriptionsByTitle"))
                .andExpect(model().attribute("visibleOutcomes", List.of(weakOutcome)));
    }

    @Test
    @WithMockUser(username = "testUser", authorities = "ROLE_USER")
    void learningPageUpdatesAfterAssessmentChange() throws Exception {

        User mockUser = new User();
        mockUser.setUsername("testUser");

        OutcomeScoreDTO oldOutcome = new OutcomeScoreDTO(
                "Building a Team",
                2,
                "text-danger",
                "Low Confidence",
                true
        );

        OutcomeScoreDTO newOutcome = new OutcomeScoreDTO(
                "Designing Content",
                1,
                "text-danger",
                "Low Confidence",
                true
        );

        when(userService.findByUsername("testUser")).thenReturn(mockUser);

        when(scoringService.getScoresForUser(mockUser))
                .thenReturn(List.of(oldOutcome))
                .thenReturn(List.of(newOutcome));

        when(learningService.getAllResourcesByOutcome()).thenReturn(Map.of(
                "Designing Content",
                List.of(new Resource("Content Resource", "https://example.com"))
        ));

        Outcome outcome = new Outcome();
        outcome.setId(1L);
        outcome.setTitle("Designing Content");
        outcome.setDescription("Description here");

        when(learningService.getAllOutcomes()).thenReturn(List.of(outcome));

        mvc.perform(get("/learning").secure(true))
                .andExpect(model().attribute("visibleOutcomes", List.of(oldOutcome)));

        mvc.perform(get("/learning").secure(true))
                .andExpect(model().attribute("visibleOutcomes", List.of(newOutcome)));
    }

    @Test
    @WithMockUser(username = "testUser", authorities = "ROLE_USER")
    void learningPageShowsEmptyStateWhenNoVisibleOutcomes() throws Exception {

        User mockUser = new User();
        mockUser.setUsername("testUser");

        when(userService.findByUsername("testUser")).thenReturn(mockUser);
        when(scoringService.getScoresForUser(mockUser)).thenReturn(List.of());
        when(learningService.getAllResourcesByOutcome()).thenReturn(Map.of());

        Outcome outcome = new Outcome();
        outcome.setId(1L);
        outcome.setTitle("Designing Content");
        outcome.setDescription("Description here");

        when(learningService.getAllOutcomes()).thenReturn(List.of(outcome));

        mvc.perform(get("/learning").secure(true))
                .andExpect(status().isOk())
                .andExpect(view().name("learning/learning"))
                .andExpect(model().attribute("visibleOutcomes", List.of()));
    }

    @Test
    @WithMockUser(username = "testUser", authorities = "ROLE_USER")
    void learningPageLoadsResourcesForVisibleOutcomes() throws Exception {

        User mockUser = new User();
        mockUser.setUsername("testUser");

        OutcomeScoreDTO outcomeScore = new OutcomeScoreDTO(
                "Designing Content",
                1,
                "text-danger",
                "Low Confidence",
                true
        );

        when(userService.findByUsername("testUser")).thenReturn(mockUser);
        when(scoringService.getScoresForUser(mockUser)).thenReturn(List.of(outcomeScore));

        Map<String, List<Resource>> resources = Map.of(
                "Designing Content",
                List.of(new Resource("Content Guide", "https://example.com"))
        );

        when(learningService.getAllResourcesByOutcome()).thenReturn(resources);

        Outcome outcome = new Outcome();
        outcome.setId(1L);
        outcome.setTitle("Designing Content");
        outcome.setDescription("Description here");

        when(learningService.getAllOutcomes()).thenReturn(List.of(outcome));

        mvc.perform(get("/learning").secure(true))
                .andExpect(status().isOk())
                .andExpect(model().attribute("resourcesByOutcome", resources));
    }

    @Test
    @WithMockUser(username = "testUser", authorities = "ROLE_USER")
    void learningPageHandlesMultipleVisibleOutcomes() throws Exception {

        User mockUser = new User();
        mockUser.setUsername("testUser");

        OutcomeScoreDTO o1 = new OutcomeScoreDTO(
                "Designing Content",
                1,
                "text-danger",
                "Low Confidence",
                true
        );

        OutcomeScoreDTO o2 = new OutcomeScoreDTO(
                "Building a Team",
                3,
                "text-warning",
                "Medium Confidence",
                true
        );

        when(userService.findByUsername("testUser")).thenReturn(mockUser);
        when(scoringService.getScoresForUser(mockUser)).thenReturn(List.of(o1, o2));

        when(learningService.getAllResourcesByOutcome()).thenReturn(Map.of());

        Outcome out1 = new Outcome();
        out1.setId(1L);
        out1.setTitle("Designing Content");
        out1.setDescription("Desc 1");

        Outcome out2 = new Outcome();
        out2.setId(2L);
        out2.setTitle("Building a Team");
        out2.setDescription("Desc 2");

        when(learningService.getAllOutcomes()).thenReturn(List.of(out1, out2));

        mvc.perform(get("/learning").secure(true))
                .andExpect(status().isOk())
                .andExpect(model().attribute("visibleOutcomes", List.of(o1, o2)));
    }

    @Test
    @WithMockUser(username = "testUser", authorities = "ROLE_USER")
    void learningPageLoadsDescriptionsForVisibleOutcomes() throws Exception {

        User mockUser = new User();
        mockUser.setUsername("testUser");

        OutcomeScoreDTO outcomeScore = new OutcomeScoreDTO(
                "Designing Content",
                1,
                "text-danger",
                "Low Confidence",
                true
        );

        when(userService.findByUsername("testUser")).thenReturn(mockUser);
        when(scoringService.getScoresForUser(mockUser)).thenReturn(List.of(outcomeScore));

        when(learningService.getAllResourcesByOutcome()).thenReturn(Map.of());

        Outcome outcome = new Outcome();
        outcome.setId(1L);
        outcome.setTitle("Designing Content");
        outcome.setDescription("Description here");

        when(learningService.getAllOutcomes()).thenReturn(List.of(outcome));

        mvc.perform(get("/learning").secure(true))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("descriptionsByTitle"))
                .andExpect(model().attribute("descriptionsByTitle",
                        Map.of("Designing Content", "Description here")));
    }
}