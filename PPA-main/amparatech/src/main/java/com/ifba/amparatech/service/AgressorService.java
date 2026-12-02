package com.ifba.amparatech.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ifba.amparatech.model.Agressor;
import com.ifba.amparatech.repository.AgressorRepository;

@Service
public class AgressorService {
    
    @Autowired
    private AgressorRepository agressorRepository;

    public List<Agressor> buscarTodos() {
        return agressorRepository.findAll();
    }

    public Optional<Agressor> buscarPorId(Long id) {
        return agressorRepository.findById(id);
    }

    public Agressor salvar(Agressor agressor) {
        return agressorRepository.save(agressor);
    }

    public void excluir(Long id) {
        agressorRepository.deleteById(id);
    }
}
