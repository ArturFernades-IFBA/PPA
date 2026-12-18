package com.ifba.amparatech.service;

import com.ifba.amparatech.model.Agente;
import com.ifba.amparatech.repository.AgenteRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class AgenteService {
    private final AgenteRepository repository;

    public AgenteService(AgenteRepository repository) {
        this.repository = repository;
    }

    public List<Agente> buscarTodos() {
        return repository.findAll();
    }

    public Optional<Agente> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public Agente salvar(Agente registro) {
        return repository.save(registro);
    }

    public void excluir(Integer id) {
        repository.deleteById(id);
    }

    public Optional<Agente> buscarPorMatricula(String matricula) {
        return repository.findByMatricula(matricula);
    }
}
