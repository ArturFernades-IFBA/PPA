package com.ifba.amparatech.service;

import com.ifba.amparatech.model.Agressor;
import com.ifba.amparatech.repository.AgressorRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class AgressorService {
    private final AgressorRepository repository;

    public AgressorService(AgressorRepository repository) {
        this.repository = repository;
    }

    public List<Agressor> buscarTodos() {
        return repository.findAll();
    }

    public Optional<Agressor> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public Agressor salvar(Agressor registro) {
        return repository.save(registro);
    }

    public void excluir(Integer id) {
        repository.deleteById(id);
    }

    public boolean existePorId(Integer id) {
        return repository.existsById(id);
    }
}
