package com.ifba.amparatech.service;

import com.ifba.amparatech.model.Ronda;
import com.ifba.amparatech.repository.RondaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class RondaService {
    private final RondaRepository repository;

    public RondaService(RondaRepository repository) {
        this.repository = repository;
    }

    public List<Ronda> buscarTodos() {
        return repository.findAll();
    }

    public Optional<Ronda> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public Ronda salvar(Ronda registro) {
        return repository.save(registro);
    }

    public void excluir(Integer id) {
        repository.deleteById(id);
    }

    public long contar() {
        return repository.count();
    }
}
