package com.ifba.amparatech;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class AmparatechApplicationTests {
    @Autowired MockMvc mvc;

    @Test
    void abrePainelDiretamente() throws Exception {
        mvc.perform(get("/api/painel")).andExpect(status().isOk())
            .andExpect(jsonPath("$.agentes[0].id_agente").isNumber());
    }

    @Test
    void registraVisitaEExibeHistorico() throws Exception {
        String pessoa = """
            {"nome":"Pessoa fictícia","cpf":"00000000001","telefone":"77000000000","endereco":"Rua fictícia"}
            """;
        for (String grupo : new String[]{"vitimas","agressores"}) {
            mvc.perform(post("/api/" + grupo)
                .contentType("application/json").content(pessoa)).andExpect(status().isCreated());
        }
        mvc.perform(post("/api/rondas").contentType("application/json").content("""
            {"vitima":1,"agressor":1,"agente":1,"data":"2025-01-01T10:00","local":"Local fictício","bairro":"Centro",
             "tipo":"ACOMPANHAMENTO","observacoes":"Visita de demonstração"}
            """)).andExpect(status().isCreated());
        mvc.perform(get("/api/painel")).andExpect(status().isOk())
            .andExpect(jsonPath("$.rondas").value(1))
            .andExpect(jsonPath("$.ocorrencias[0].ronda.bairro").value("Centro"));
    }
}
