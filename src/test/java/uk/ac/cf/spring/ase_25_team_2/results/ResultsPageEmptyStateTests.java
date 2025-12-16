package uk.ac.cf.spring.ase_25_team_2.results;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.AssessmentItem;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.AssessmentItemRepository;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.AssessmentItemService;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.UserAssessmentStatusRepository;
import uk.ac.cf.spring.ase_25_team_2.outcome.Outcome;
import uk.ac.cf.spring.ase_25_team_2.outcome.OutcomeRepository;
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkillsService;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import uk.ac.cf.spring.ase_25_team_2.users.UserService;

import java.util.Collections;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ResultsPageController.class)
public class ResultsPageEmptyStateTests {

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
    @DisplayName("Should handle empty skills list gracefully (System Empty State)")
    public void shouldHandleEmptySkillsList() throws Exception {
        // 1. Mock User
        User mockUser = new User();
        mockUser.setId(1L);
        mockUser.setUsername("testuser");
        given(userService.findByUsername("testuser")).willReturn(mockUser);

        // 2. Mock Empty Data
        given(transferableSkillsService.getScoredSkillsForUser(1L)).willReturn(Collections.emptyList());
        given(assessmentService.getLastActivityDate(1L)).willReturn("Never");
        given(assessmentService.getCompletionPercentage(1L)).willReturn(0);
        given(outcomeRepository.findAll()).willReturn(Collections.emptyList()); // No outcomes exist

        // 3. Perform
        mockMvc.perform(get("/results").secure(true))
                .andExpect(status().isOk())
                .andExpect(view().name("results/results"))
                .andExpect(model().attribute("strengths", empty()))
                .andExpect(model().attribute("weaknesses", empty()))
                .andExpect(model().attribute("outcomeScores", empty()));
    }

    @Test
    @WithMockUser(username = "testuser", roles = "USER")
    @DisplayName("Should show 'Not Completed' when Outcome exists but user hasn't answered")
    public void shouldShowNotCompleted_WhenUserHasNoActivity() throws Exception {
        // 1. Mock User
        User mockUser = new User();
        mockUser.setId(1L);
        mockUser.setUsername("testuser");
        given(userService.findByUsername("testuser")).willReturn(mockUser);

        // 2. Mock Outcomes (System has 1 outcome)
        Outcome outcome = new Outcome();
        outcome.setId(10L);
        outcome.setTitle("Digital Safety");
        given(outcomeRepository.findAll()).willReturn(List.of(outcome));

        // 3. Mock Questions (System has questions for that outcome)
        AssessmentItem q1 = new AssessmentItem(); q1.setId(100L);
        given(assessmentItemRepository.findByOutcomeIdOrderByIdAsc(10L)).willReturn(List.of(q1));

        // 4. Mock Status (User has NOT answered anything)
        // We simply don't mock statusRepository.findById(...).
        // Mockito returns Optional.empty() by default, which simulates "No answer found".

        // 5. Perform
        mockMvc.perform(get("/results").secure(true))
                .andExpect(status().isOk())
                // Verify the model contains the logic for "Not Completed"
                .andExpect(model().attribute("outcomeScores", hasItem(allOf(
                        hasProperty("outcomeTitle", is("Digital Safety")),
                        hasProperty("completed", is(false)),       // MUST be false
                        hasProperty("message", is("Not Completed")) // MUST be "Not Completed"
                ))));
    }
}
