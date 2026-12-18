package com.ifba.amparatech.service;

import com.ifba.amparatech.model.Ocorrencia;
import com.ifba.amparatech.repository.OcorrenciaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class OcorrenciaService {
    private final OcorrenciaRepository repository;

    public OcorrenciaService(OcorrenciaRepository repository) {
        this.repository = repository;
    }

    public List<Ocorrencia> buscarTodos() {
        return repository.findAll();
    }

    public Optional<Ocorrencia> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public Ocorrencia salvar(Ocorrencia registro) {
        return repository.save(registro);
    }

    public void excluir(Integer id) {
        repository.deleteById(id);
    }
    public List<Ocorrencia> buscarPorRonda(com.ifba.amparatech.model.Ronda ronda) {
        return repository.findByRonda(ronda);
    }
}
