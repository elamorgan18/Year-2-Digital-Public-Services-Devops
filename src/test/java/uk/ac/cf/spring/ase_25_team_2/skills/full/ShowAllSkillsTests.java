package uk.ac.cf.spring.ase_25_team_2.skills.full;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkillsServiceImpl;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "testUser", roles = "USER")
public class ShowAllSkillsTests {

    @Autowired
    private TransferableSkillsServiceImpl skillServiceImpl;

    @Autowired
    private MockMvc mvc;

    @Test
    public void shouldDisplayAllSkills() throws Exception {
        MvcResult result = mvc
                .perform(get("/transferable-skills").secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // check that seeded skills are present in the HTML
        assertTrue(content.contains("Stakeholder engagement"));
        assertTrue(content.contains("Interpersonal skills"));
        assertTrue(content.contains("Problem-solving"));
        assertTrue(content.contains("Adaptability"));
        assertTrue(content.contains("Communication"));
    }


}
