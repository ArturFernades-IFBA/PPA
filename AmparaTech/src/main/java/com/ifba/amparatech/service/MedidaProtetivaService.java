package com.ifba.amparatech.service;

import com.ifba.amparatech.model.Medida_protetiva;
import com.ifba.amparatech.repository.Medida_protetivaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class MedidaProtetivaService {
    private final Medida_protetivaRepository repository;

    public MedidaProtetivaService(Medida_protetivaRepository repository) {
        this.repository = repository;
    }

    public List<Medida_protetiva> buscarTodos() {
        return repository.findAll();
    }

    public Optional<Medida_protetiva> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public Medida_protetiva salvar(Medida_protetiva registro) {
        return repository.save(registro);
    }

    public void excluir(Integer id) {
        repository.deleteById(id);
    }
}
