package uk.ac.cf.spring.ase_25_team_2.admin.full;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.AssessmentItemRepository;
import uk.ac.cf.spring.ase_25_team_2.outcome.Outcome;
import uk.ac.cf.spring.ase_25_team_2.outcome.OutcomeRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "admin", roles = "ADMIN")
public class AdminAssessmentManagementTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private OutcomeRepository outcomeRepository;

    @Autowired
    private AssessmentItemRepository assessmentItemRepository;

    @Test
    public void shouldShowManagementPage() throws Exception {
        MvcResult result = mvc.perform(get("/admin/assessments/manage").secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();
        assertTrue(content.contains("Assessment Management"));
        assertTrue(content.contains("Building a Team"));
    }

    @Test
    @WithMockUser(username = "user", roles = "USER")
    public void shouldDenyAccessToNonAdmin() throws Exception {
        mvc.perform(get("/admin/assessments/manage").secure(true))
                .andExpect(status().is3xxRedirection());
    }

    @Test
    public void shouldShowEditAssessmentPage() throws Exception {
        MvcResult result = mvc.perform(get("/admin/assessments/edit/1").secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();
        assertTrue(content.contains("Edit Assessment: Building a Team"));
    }

    @Test
    public void shouldCreateNewAssessment() throws Exception {
        mvc.perform(post("/admin/assessments/outcome/create").secure(true)
                        .param("title", "Test Assessment")
                        .param("description", "Test description")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection());

        List<Outcome> outcomes = outcomeRepository.findAll();
        boolean exists = outcomes.stream()
                .anyMatch(o -> o.getTitle().equals("Test Assessment"));
        assertTrue(exists);
    }

    @Test
    public void shouldUpdateAssessment() throws Exception {
        mvc.perform(post("/admin/assessments/outcome/edit/1").secure(true)
                        .param("title", "Updated Title")
                        .param("description", "Updated description")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/assessments/edit/1"));

        Outcome outcome = outcomeRepository.findById(1L).get();
        assertTrue(outcome.getTitle().equals("Updated Title"));
    }

    @Test
    public void shouldDeleteAssessment() throws Exception {
        mvc.perform(post("/admin/assessments/outcome/delete/5").secure(true)
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/assessments/manage"));

        assertFalse(outcomeRepository.existsById(5L));
    }

    @Test
    public void shouldShowCreateQuestionPage() throws Exception {
        MvcResult result = mvc.perform(get("/admin/assessments/question/create").secure(true)
                        .param("outcomeId", "1"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();
        assertTrue(content.contains("Create New Question"));
        assertTrue(content.contains("Building a Team"));
    }

    @Test
    public void shouldCreateNewQuestion() throws Exception {
        long initialCount = assessmentItemRepository.findByOutcomeIdOrderByIdAsc(1L).size();

        mvc.perform(post("/admin/assessments/question/create").secure(true)
                        .param("outcomeId", "1")
                        .param("title", "Test Question")
                        .param("capability", "Test Capability")
                        .param("description", "Test description")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/assessments/edit/1"));

        long newCount = assessmentItemRepository.findByOutcomeIdOrderByIdAsc(1L).size();
        assertTrue(newCount > initialCount);
    }

    @Test
    public void shouldShowEditQuestionPage() throws Exception {
        MvcResult result = mvc.perform(get("/admin/assessments/question/edit/1").secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();
        assertTrue(content.contains("Edit Question"));
    }

    @Test
    public void shouldUpdateQuestion() throws Exception {
        mvc.perform(post("/admin/assessments/question/edit/1").secure(true)
                        .param("title", "Updated Question Title")
                        .param("capability", "Updated Capability")
                        .param("description", "Updated description")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection());

        assertTrue(assessmentItemRepository.findById(1L).get().getTitle().equals("Updated Question Title"));
    }

    @Test
    public void shouldDeleteQuestion() throws Exception {
        mvc.perform(post("/admin/assessments/question/delete/1").secure(true)
                        .param("outcomeId", "1")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/assessments/edit/1"));

        assertFalse(assessmentItemRepository.existsById(1L));
    }
}
