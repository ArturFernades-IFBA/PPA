package com.ifba.amparatech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ifba.amparatech.service.VitimaService;
import com.ifba.amparatech.service.AgenteService;
import com.ifba.amparatech.service.AgressorService;
import com.ifba.amparatech.service.MedidaProtetivaService;
import com.ifba.amparatech.service.OcorrenciaService;
import com.ifba.amparatech.service.RondaService;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Map;
import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/api/painel")
public class PainelController {
    @Autowired
    private AgenteService agentes;
    @Autowired
    private VitimaService vitimas;
    @Autowired
    private AgressorService agressores;
    @Autowired
    private MedidaProtetivaService medidas;
    @Autowired
    private OcorrenciaService ocorrencias;
    @Autowired
    private RondaService rondas;

    @GetMapping
    @Transactional
    public Map<String,Object> carregar() {
        Map<String, Object> painel = new java.util.LinkedHashMap<>();
        painel.put("agentes", agentes.buscarTodos());
        painel.put("vitimas", vitimas.buscarTodos());
        painel.put("agressores", agressores.buscarTodos());
        painel.put("medidas", medidas.buscarTodos());
        painel.put("ocorrencias", ocorrencias.buscarTodos());
        painel.put("rondas", rondas.contar());
        painel.put("hoje", LocalDate.now(ZoneId.of("America/Bahia")));
        return painel;
    }
}
