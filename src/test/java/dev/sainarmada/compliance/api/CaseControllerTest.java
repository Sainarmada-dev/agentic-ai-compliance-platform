package dev.sainarmada.compliance.api;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest
@AutoConfigureMockMvc
class CaseControllerTest {
    @Autowired MockMvc mvc;
    @Test void createCase() throws Exception {
        mvc.perform(post("/api/v1/cases").contentType(MediaType.APPLICATION_JSON)
            .content("{\"customerName\":\"Demo\",\"customerType\":\"CORPORATE\",\"countryCode\":\"IN\",\"politicallyExposed\":true}"))
            .andExpect(status().isCreated()).andExpect(jsonPath("$.assessment.score").value(55))
            .andExpect(jsonPath("$.assessment.decisionStatus").value("PENDING_HUMAN_REVIEW"));
    }
    @Test void invalidCase() throws Exception {
        mvc.perform(post("/api/v1/cases").contentType(MediaType.APPLICATION_JSON).content("{}"))
            .andExpect(status().isBadRequest());
    }
    @Test void unknownCase() throws Exception {
        mvc.perform(get("/api/v1/cases/00000000-0000-0000-0000-000000000000")).andExpect(status().isNotFound());
    }
}
