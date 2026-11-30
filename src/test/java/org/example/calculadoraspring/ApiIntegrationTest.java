package org.example.calculadoraspring;

import org.example.calculadoraspring.security.JwtUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtUtil jwtUtil;

    @Test
    void autenticarSemTokenEhPermitido() throws Exception {
        mockMvc.perform(post("/autenticar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"usuario\":\"user\",\"senha\":\"senha\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").exists())
                .andExpect(jsonPath("$.tipo").value("Bearer"));
    }

    @Test
    void apiSemTokenRetorna401() throws Exception {
        mockMvc.perform(post("/api/calcular")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"valor1\":1,\"valor2\":2,\"opt\":1}"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void apiComTokenInvalidoRetorna401() throws Exception {
        mockMvc.perform(post("/api/calcular")
                        .header("Authorization", "Bearer token-invalido")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"valor1\":1,\"valor2\":2,\"opt\":1}"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void apiComTokenValidoRetorna200() throws Exception {
        String token = jwtUtil.generateToken("user", "senha");

        mockMvc.perform(post("/api/calcular")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"valor1\":10,\"valor2\":5,\"opt\":1}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.operacao").value("SOMA"))
                .andExpect(jsonPath("$.valor1").value(10.0))
                .andExpect(jsonPath("$.valor2").value(5.0))
                .andExpect(jsonPath("$.resultado").value(15.0))
                .andExpect(jsonPath("$.mensagem").value("Resultado da soma: 10 + 5 = 15."));
    }

    @Test
    void apiComTokenValidoEOptAusenteRetorna400() throws Exception {
        String token = jwtUtil.generateToken("user", "senha");

        mockMvc.perform(post("/api/calcular")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"valor1\":10,\"valor2\":5}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.erro").value("Requisição inválida."))
                .andExpect(jsonPath("$.detalhes[0]").value("opt: O campo opt é obrigatório."));
    }

    @Test
    void apiComTokenValidoEOptInvalidoRetorna400() throws Exception {
        String token = jwtUtil.generateToken("user", "senha");

        mockMvc.perform(post("/api/calcular")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"valor1\":10,\"valor2\":5,\"opt\":9}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.erro").value("Requisição inválida."));
    }

    @Test
    void apiComTokenValidoEValorAusenteRetorna400() throws Exception {
        String token = jwtUtil.generateToken("user", "senha");

        mockMvc.perform(post("/api/calcular")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"valor2\":5,\"opt\":1}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.erro").value("Requisição inválida."))
                .andExpect(jsonPath("$.detalhes[0]").value("valor1: O campo valor1 é obrigatório."));
    }

    @Test
    void apiComTokenValidoEJsonInvalidoRetorna400() throws Exception {
        String token = jwtUtil.generateToken("user", "senha");

        mockMvc.perform(post("/api/calcular")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("isso não é json"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.erro").value("JSON inválido."));
    }
}
