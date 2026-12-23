package ma.fsr.tp1;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import java.util.Map;

@SpringBootTest
@AutoConfigureMockMvc
class CabinetApiTest {
    @Autowired
    MockMvc mvc;
    @Autowired
    ObjectMapper json;

    private long create(String path, Map<String, Object> data) throws Exception {
        String body = mvc
                .perform(post(path).contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(data)))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        return json.readTree(body).get("id").asLong();
    }

    @Test
    void parcours() throws Exception {
        long p = create("/api/patients",
                Map.of("nom", "Amina", "dateNaissance", "1990-01-01", "genre", "F", "telephone", "0600000000"));
        long m = create("/api/medecins",
                Map.of("nom", "Karim", "specialite", "Cardiologie", "email", "karim@example.test"));
        long r = create("/api/rendez-vous",
                Map.of("dateRdv", "2026-12-24", "statut", "PLANIFIE", "patientId", p, "medecinId", m));
        create("/api/consultations", Map.of("dateConsultation", "2026-12-24", "rapport", "Bilan", "rendezVousId", r));
        mvc.perform(get("/api/patients")).andExpect(status().isOk()).andExpect(jsonPath("$[0].nom").value("Amina"));
        mvc.perform(get("/api/medecins")).andExpect(status().isOk()).andExpect(jsonPath("$[0].nom").value("Karim"));
        mvc.perform(get("/api/rendez-vous")).andExpect(status().isOk())
                .andExpect(jsonPath("$[0].patient.nom").value("Amina"))
                .andExpect(jsonPath("$[0].medecin.nom").value("Karim"));
        mvc.perform(get("/api/consultations")).andExpect(status().isOk())
                .andExpect(jsonPath("$[0].rapport").value("Bilan"));
        mvc.perform(post("/api/rendez-vous").contentType(MediaType.APPLICATION_JSON)
                .content(json.writeValueAsString(
                        Map.of("dateRdv", "2026-12-24", "statut", "PLANIFIE", "patientId", 999999, "medecinId", m))))
                .andExpect(status().isNotFound());
        mvc.perform(post("/api/consultations").contentType(MediaType.APPLICATION_JSON)
                .content(json.writeValueAsString(
                        Map.of("dateConsultation", "2026-12-24", "rapport", "Doublon", "rendezVousId", r))))
                .andExpect(status().isConflict());
    }
}