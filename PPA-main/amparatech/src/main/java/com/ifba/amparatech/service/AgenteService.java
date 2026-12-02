package com.ifba.amparatech.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ifba.amparatech.model.Agente;
import com.ifba.amparatech.repository.AgenteRepository;

@Service
public class AgenteService {
    @Autowired
    private AgenteRepository agenteRepository;

    public List<Agente> buscarTodos() {
        return agenteRepository.findAll();
    }

    public Optional<Agente> buscarPorId(Long id) {
        return agenteRepository.findById(id);
    }

    public Agente salvar(Agente agente) {
        return agenteRepository.save(agente);
    }

    public void excluir(Long id) {
        agenteRepository.deleteById(id);
    }

}
