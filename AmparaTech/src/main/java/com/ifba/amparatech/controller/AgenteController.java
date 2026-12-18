package com.ifba.amparatech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ifba.amparatech.service.AgenteService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import jakarta.transaction.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import com.ifba.amparatech.model.Agente;

@RestController
@RequestMapping("/api/agentes")
public class AgenteController {
    @Autowired
    private AgenteService agentes;

    @GetMapping
    public java.util.List<Agente> listar() {
        return agentes.buscarTodos();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void incluirAgente(@Valid @RequestBody AgenteRequest p) {
        Agente v = new Agente();
        preencherESalvar(v, p);
    }

    @GetMapping("/{id}")
    public Agente buscarPorId(@PathVariable int id) {
        return agentes.buscarPorId(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro inexistente."));
    }

    @PutMapping("/{id}")
    @Transactional
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void atualizar(@PathVariable int id, @Valid @RequestBody AgenteRequest p) {
        Agente v = buscarPorId(id);
        preencherESalvar(v, p);
    }

    @DeleteMapping("/{id}")
    @Transactional
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable int id) {
        buscarPorId(id);
        agentes.excluir(id);
    }

    private void preencherESalvar(Agente v, AgenteRequest p) {
        v.setNome(p.getNome().strip());
        v.setMatricula(p.getMatricula().strip());
        v.setPosto(p.getPosto());
        v.setContato(p.getContato());
        agentes.salvar(v);
    }
    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public void conflito() {
    }
}
