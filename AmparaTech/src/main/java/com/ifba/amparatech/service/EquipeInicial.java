package com.ifba.amparatech.service;

import org.springframework.boot.ApplicationArguments;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import com.ifba.amparatech.model.Agente;

@Component
public class EquipeInicial implements ApplicationRunner {
    @Autowired
    private AgenteService agentes;

    @Override
    public void run(ApplicationArguments args) {
        if (agentes.buscarTodos().isEmpty()) {
            Agente agente = new Agente();
            agente.setNome("Agente de demonstração");
            agente.setMatricula("DEMO-01");
            agentes.salvar(agente);
        }
    }
}
