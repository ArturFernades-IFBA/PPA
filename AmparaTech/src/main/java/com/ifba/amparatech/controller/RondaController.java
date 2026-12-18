package com.ifba.amparatech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ifba.amparatech.service.RondaService;
import com.ifba.amparatech.service.AgenteService;
import com.ifba.amparatech.service.OcorrenciaService;
import com.ifba.amparatech.service.PessoasService;
import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.time.ZoneId;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.ifba.amparatech.model.*;

@RestController
@RequestMapping("/api/rondas")
public class RondaController {
    @Autowired
    private RondaService rondas;
    @Autowired
    private AgenteService agentes;
    @Autowired
    private OcorrenciaService ocorrencias;
    @Autowired
    private PessoasService pessoas;

    @PostMapping
    @Transactional
    @ResponseStatus(HttpStatus.CREATED)
    public void registrar(@Valid @RequestBody FormularioRonda v) {
        Ronda ronda = new Ronda();
        Ocorrencia ocorrencia = new Ocorrencia();
        preencherESalvar(ronda, v, ocorrencia);
    }
    @GetMapping
    public java.util.List<Ronda> listar() {
        return rondas.buscarTodos();
    }

    @GetMapping("/{id}")
    public Ronda buscarPorId(@PathVariable int id) {
        return rondas.buscarPorId(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro inexistente."));
    }

    @PutMapping("/{id}")
    @Transactional
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void atualizar(@PathVariable int id, @Valid @RequestBody FormularioRonda v) {
        Ronda ronda = buscarPorId(id);
        var vinculadas = ocorrencias.buscarPorRonda(ronda);
        if (vinculadas.size() > 1) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Há múltiplas ocorrências nesta ronda.");
        }
        Ocorrencia ocorrencia = vinculadas.isEmpty() ? new Ocorrencia() : vinculadas.get(0);
        preencherESalvar(ronda, v, ocorrencia);
    }

    @DeleteMapping("/{id}")
    @Transactional
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable int id) {
        Ronda ronda = buscarPorId(id);
        for (Ocorrencia vinculada : ocorrencias.buscarPorRonda(ronda)) {
            ocorrencias.excluir(vinculada.getId_ocorrencia());
        }
        rondas.excluir(id);
    }

    private void preencherESalvar(Ronda ronda, FormularioRonda v, Ocorrencia ocorrencia) {
        if (v.getData().isAfter(LocalDateTime.now(ZoneId.of("America/Bahia")).plusMinutes(1)))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A ronda deve ter ocorrido.");
        ronda.setVitima(pessoas.buscarVitima(v.getVitima()));
        ronda.setAgressor(pessoas.buscarAgressor(v.getAgressor()));
        Agente agente = agentes.buscarPorId(v.getAgente()).orElse(null);
        if (agente == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Selecione um agente cadastrado.");
        }
        ronda.setAgente(agente);
        ronda.setData_hora(v.getData());
        ronda.setBairro(v.getBairro().strip());
        ronda.setLocal(v.getLocal().strip());
        ronda.setSituacao(Situacao.CONCLUIDA);
        ronda.setObservacoes(v.getObservacoes().strip());
        ocorrencia.setRonda(rondas.salvar(ronda));
        ocorrencia.setTipo(v.getTipo());
        ocorrencia.setDescricao(ronda.getObservacoes());
        ocorrencia.setData_hora(v.getData());
        ocorrencias.salvar(ocorrencia);
    }
}
