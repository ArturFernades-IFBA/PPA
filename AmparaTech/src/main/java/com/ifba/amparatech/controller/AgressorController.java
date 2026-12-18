package com.ifba.amparatech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ifba.amparatech.service.AgressorService;
import jakarta.validation.Valid;
import jakarta.transaction.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import com.ifba.amparatech.model.Agressor;

@RestController
@RequestMapping("/api/agressores")
public class AgressorController {
    @Autowired
    private AgressorService agressores;

    @GetMapping
    public java.util.List<Agressor> listar() {
        return agressores.buscarTodos();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void incluirAgressor(@Valid @RequestBody PessoaRequest p) {
        Agressor a = new Agressor();
        preencherESalvar(a, p);
    }
    @GetMapping("/{id}")
    public Agressor buscarPorId(@PathVariable int id) {
        return agressores.buscarPorId(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro inexistente."));
    }

    @PutMapping("/{id}")
    @Transactional
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void atualizar(@PathVariable int id, @Valid @RequestBody PessoaRequest p) {
        Agressor a = buscarPorId(id);
        preencherESalvar(a, p);
    }

    @DeleteMapping("/{id}")
    @Transactional
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable int id) {
        buscarPorId(id);
        agressores.excluir(id);
    }

    private void preencherESalvar(Agressor a, PessoaRequest p) {
        a.setNome(p.getNome().strip());
        a.setCpf(p.getCpf());
        a.setEndereco(p.getEndereco().strip());
        a.setTelefone(p.getTelefone());
        agressores.salvar(a);
    }
}
