package com.ifba.amparatech.service;

import com.ifba.amparatech.model.Vitima;
import com.ifba.amparatech.repository.VitimaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class VitimaService {
    private final VitimaRepository repository;

    public VitimaService(VitimaRepository repository) {
        this.repository = repository;
    }

    public List<Vitima> buscarTodos() {
        return repository.findAll();
    }

    public Optional<Vitima> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public Vitima salvar(Vitima registro) {
        return repository.save(registro);
    }

    public void excluir(Integer id) {
        repository.deleteById(id);
    }

    public boolean existePorId(Integer id) {
        return repository.existsById(id);
    }
}
