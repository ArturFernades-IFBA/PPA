package com.ifba.amparatech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ifba.amparatech.service.VitimaService;
import jakarta.validation.Valid;
import jakarta.transaction.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import com.ifba.amparatech.model.Vitima;

@RestController
@RequestMapping("/api/vitimas")
public class VitimaController {
    @Autowired
    private VitimaService vitimas;

    @GetMapping
    public java.util.List<Vitima> listar() {
        return vitimas.buscarTodos();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void incluirVitima(@Valid @RequestBody PessoaRequest p) {
        Vitima v = new Vitima();
        preencherESalvar(v, p);
    }
    @GetMapping("/{id}")
    public Vitima buscarPorId(@PathVariable int id) {
        return vitimas.buscarPorId(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro inexistente."));
    }

    @PutMapping("/{id}")
    @Transactional
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void atualizar(@PathVariable int id, @Valid @RequestBody PessoaRequest p) {
        Vitima v = buscarPorId(id);
        preencherESalvar(v, p);
    }

    @DeleteMapping("/{id}")
    @Transactional
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable int id) {
        buscarPorId(id);
        vitimas.excluir(id);
    }

    private void preencherESalvar(Vitima v, PessoaRequest p) {
        v.setNome(p.getNome().strip());
        v.setCpf(p.getCpf());
        v.setEndereco(p.getEndereco().strip());
        v.setTelefone(p.getTelefone());
        vitimas.salvar(v);
    }
}
