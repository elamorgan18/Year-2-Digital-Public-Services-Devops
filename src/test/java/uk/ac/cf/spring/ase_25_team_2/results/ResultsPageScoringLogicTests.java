package uk.ac.cf.spring.ase_25_team_2.results;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.*;
import uk.ac.cf.spring.ase_25_team_2.outcome.Outcome;
import uk.ac.cf.spring.ase_25_team_2.outcome.OutcomeRepository;
import uk.ac.cf.spring.ase_25_team_2.skills.ScoredSkillDTO;
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkillsService;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import uk.ac.cf.spring.ase_25_team_2.users.UserService;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.refEq;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ResultsPageController.class)
public class ResultsPageScoringLogicTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean private UserService userService;
    @MockBean private TransferableSkillsService transferableSkillsService;
    @MockBean private AssessmentItemService assessmentService;
    @MockBean private OutcomeRepository outcomeRepository;
    @MockBean private AssessmentItemRepository assessmentItemRepository;
    @MockBean private UserAssessmentStatusRepository statusRepository;

    @Test
    @WithMockUser(username = "testuser", roles = "USER")
    @DisplayName("Should correctly calculate Confidence Scores and handle Not Completed outcomes")
    public void shouldCalculateConfidenceScoresCorrectly() throws Exception {
        // 1. Mock User
        User mockUser = new User();
        mockUser.setId(1L);
        mockUser.setUsername("testuser");
        given(userService.findByUsername("testuser")).willReturn(mockUser);

        // 2. Mock Outcomes
        Outcome outcomeHigh = new Outcome(); outcomeHigh.setId(10L); outcomeHigh.setTitle("High Confidence Outcome");
        Outcome outcomeLow = new Outcome(); outcomeLow.setId(20L); outcomeLow.setTitle("Low Confidence Outcome");
        Outcome outcomeIncomplete = new Outcome(); outcomeIncomplete.setId(30L); outcomeIncomplete.setTitle("Incomplete Outcome");

        given(outcomeRepository.findAll()).willReturn(Arrays.asList(outcomeHigh, outcomeLow, outcomeIncomplete));

        // 3. Mock Questions for each outcome
        // Create distinct lists of questions for each outcome
        List<AssessmentItem> questionsHigh = Arrays.asList(item(11L), item(12L), item(13L), item(14L), item(15L));
        List<AssessmentItem> questionsLow = Arrays.asList(item(21L), item(22L), item(23L), item(24L), item(25L));
        List<AssessmentItem> questionsIncomplete = Arrays.asList(item(31L), item(32L), item(33L), item(34L), item(35L));

        given(assessmentItemRepository.findByOutcomeIdOrderByIdAsc(10L)).willReturn(questionsHigh);
        given(assessmentItemRepository.findByOutcomeIdOrderByIdAsc(20L)).willReturn(questionsLow);
        given(assessmentItemRepository.findByOutcomeIdOrderByIdAsc(30L)).willReturn(questionsIncomplete);

        // 4. Mock User Answers (Status)

        // Scenario A: High Confidence (4/5 Yes)
        mockStatus(1L, 11L, true, "Yes");
        mockStatus(1L, 12L, true, "Yes");
        mockStatus(1L, 13L, true, "Yes");
        mockStatus(1L, 14L, true, "Yes");
        mockStatus(1L, 15L, true, "No");

        // Scenario B: Low Confidence (1/5 Yes)
        mockStatus(1L, 21L, true, "No");
        mockStatus(1L, 22L, true, "No");
        mockStatus(1L, 23L, true, "No");
        mockStatus(1L, 24L, true, "Yes");
        mockStatus(1L, 25L, true, "No");

        // Scenario C: Incomplete (Only 2/5 answered)
        mockStatus(1L, 31L, true, "Yes");
        mockStatus(1L, 32L, true, "Yes");
        // Items 33, 34, 35 are NOT mocked, so repository returns Optional.empty(), simulating unanswered

        // 5. Run Test
        mockMvc.perform(get("/results").secure(true))
                .andExpect(status().isOk())
                .andExpect(view().name("results/results"))
                .andExpect(model().attributeExists("outcomeScores"))

                // Validate High Confidence Item (Score should be 4)
                .andExpect(model().attribute("outcomeScores", hasItem(allOf(
                        hasProperty("outcomeTitle", is("High Confidence Outcome")),
                        hasProperty("score", is(4)),
                        hasProperty("message", is("High Confidence")),
                        hasProperty("completed", is(true))
                ))))

                // Validate Low Confidence Item (Score should be 1)
                .andExpect(model().attribute("outcomeScores", hasItem(allOf(
                        hasProperty("outcomeTitle", is("Low Confidence Outcome")),
                        hasProperty("score", is(1)),
                        hasProperty("message", is("Low Confidence")),
                        hasProperty("completed", is(true))
                ))))

                // Validate Incomplete Item (Completed should be false)
                .andExpect(model().attribute("outcomeScores", hasItem(allOf(
                        hasProperty("outcomeTitle", is("Incomplete Outcome")),
                        hasProperty("completed", is(false))
                ))));
    }

    // Helper to create item
    private AssessmentItem item(Long id) {
        AssessmentItem item = new AssessmentItem();
        item.setId(id);
        return item;
    }

    // Helper to mock status repository
    private void mockStatus(Long userId, Long itemId, boolean complete, String answer) {
        // Construct ID using setters as provided class only has NoArgs constructor
        UserAssessmentStatusId id = new UserAssessmentStatusId();
        id.setUser(userId);
        id.setAssessmentItem(itemId);

        UserAssessmentStatus status = new UserAssessmentStatus();
        status.setComplete(complete);
        status.setStatusLevel(answer);

        // KEY FIX: Use refEq(id) to match by field values, ignoring strict object identity
        given(statusRepository.findById(refEq(id))).willReturn(Optional.of(status));
    }
}