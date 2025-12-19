package uk.ac.cf.spring.ase_25_team_2.assessment.full;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// REQUIRED IMPORT: Using Hamcrest's containsString for content verification
import static org.hamcrest.Matchers.containsString;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@ActiveProfiles("test")
public class AssessmentTests {

    @Autowired
    private MockMvc mvc;

    // Constants based on data.sql for the "Building a Team" assessment (Outcome ID 1)
    private static final long OUTCOME_ID_1 = 1L;
    private static final long QUESTION_ID_1 = 1L;
    private static final String QUESTION_1_TITLE = "I can establish clear roles and responsibilities";
    // Skill ID 5 is "Communication" and is linked to question 1 in data.sql
    private static final String SKILL_1_TITLE = "Communication";

    /**
     * Test 1: Displaying the information on dashboard and questions.
     * Verifies correct content and initial 'Not Started' status.
     */
    @Test
    @WithMockUser(username = "robbie11", roles = "USER")
    public void shouldDisplayDashboardAndQuestionInfo() throws Exception {

        // 1. Check Dashboard Load and Initial Status
        MvcResult dashboardResult = mvc.perform(get("/assessment/dashboard").secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String dashboardContent = dashboardResult.getResponse().getContentAsString();

        // Verify the presence of the assessment and its default status
        assertTrue(dashboardContent.contains("Building a Team"), "Dashboard should contain Assessment Title 'Building a Team'");
        assertTrue(dashboardContent.contains(">Not Started<"), "Dashboard should show 'Not Started' status initially.");


        // 2. Check Question Page Load and associated skills content
        mvc.perform(get("/assessment/question/0").secure(true)
                        .param("outcomeId", String.valueOf(OUTCOME_ID_1)))
                .andDo(print())
                .andExpect(status().isOk())
                // CORRECTED USAGE: Verify the question title is loaded
                .andExpect(content().string(containsString(QUESTION_1_TITLE)))
                // CORRECTED USAGE: Verify an associated transferable skill is present
                .andExpect(content().string(containsString(SKILL_1_TITLE)));
    }

    /**
     * Test 2: Saving the data from the assessment.
     * Verifies correct redirect after saving and that the dashboard status updates for the user.
     */
    @Test
    @WithMockUser(username = "robbie11", roles = "USER")
    public void shouldSubmitAnswerAndSaveStatusAndUpdateDashboard() throws Exception {

        // 1. Submit an answer for the first question (saves data linked to the 'robbie11' user ID)
        mvc.perform(post("/assessment/submit").secure(true).with(csrf())
                        .param("currentIndex", "0")
                        .param("outcomeId", String.valueOf(OUTCOME_ID_1))
                        .param("questionId", String.valueOf(QUESTION_ID_1))
                        .param("userAnswer", "YES"))
                .andDo(print())
                .andExpect(status().is3xxRedirection())
                // Verify redirection to the next question (index 1)
                .andExpect(redirectedUrl("/assessment/question/1?outcomeId=" + OUTCOME_ID_1));

        // 2. Verify the Dashboard status is now "To Be Completed"
        MvcResult dashboardResult = mvc.perform(get("/assessment/dashboard").secure(true).with(csrf()))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String dashboardContent = dashboardResult.getResponse().getContentAsString();

        // Check for the status badge class and text for "To Be Completed"
        assertTrue(
                dashboardContent.contains("badge bg-warning text-dark") && dashboardContent.contains("To Be Completed"),
                "Dashboard should show 'To Be Completed' status after one question is answered for the user."
        );
    }
}