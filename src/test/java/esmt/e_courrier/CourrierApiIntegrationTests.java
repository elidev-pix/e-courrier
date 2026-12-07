package esmt.e_courrier;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class CourrierApiIntegrationTests {
    @Autowired MockMvc mvc;

    private MockHttpSession login(String email) throws Exception {
        String body="{\"email\":\""+email+"\",\"password\":\"ChangeMe2026!\"}";
        MvcResult result=mvc.perform(post("/api/auth/login").with(SecurityMockMvcRequestPostProcessors.csrf())
                .contentType(MediaType.APPLICATION_JSON).content(body))
            .andExpect(status().isOk()).andReturn();
        return (MockHttpSession) result.getRequest().getSession(false);
    }

    @Test void healthEndpointIsPublic() throws Exception {
        mvc.perform(get("/api/health")).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("UP"));
    }

    @Test void bureauOrdreCanCreateIncomingMailWithPdfAndReadItBack() throws Exception {
        MockHttpSession session=login("bureau@ecourrier.local");
        String payload="""
            {"type":"ARRIVE","dateEnregistrement":"2026-12-07","dateReception":"2026-12-07",
             "objet":"Courrier de test CI","reference":"CI-TEST-001","confidentiel":false,
             "expediteurNom":"TRAORE","expediteurPrenom":"Moussa","expediteurOrganisme":false}
            """;
        MockMultipartFile courrier=new MockMultipartFile("courrier","courrier.json","application/json",payload.getBytes());
        MockMultipartFile pdf=new MockMultipartFile("files","piece.pdf","application/pdf","%PDF-test".getBytes());
        mvc.perform(multipart("/api/courriers").file(courrier).file(pdf).session(session).with(SecurityMockMvcRequestPostProcessors.csrf()))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.type").value("ARRIVE"))
            .andExpect(jsonPath("$.numeroRecepisse").isNotEmpty())
            .andExpect(jsonPath("$.piecesJointes.length()").value(1));
        mvc.perform(get("/api/courriers").session(session))
            .andExpect(status().isOk()).andExpect(jsonPath("$[0].objet").value("Courrier de test CI"));
    }

    @Test void nonDirectorCannotConsultInternalAgentDirectory() throws Exception {
        MockHttpSession session=login("traitant@ecourrier.local");
        mvc.perform(get("/api/agents").session(session)).andExpect(status().isForbidden());
    }
}