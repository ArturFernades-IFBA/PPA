package com.ifba.amparatech.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ifba.amparatech.model.Agente;

public interface AgenteRepository extends JpaRepository<Agente, Integer> {
    java.util.Optional<Agente> findByMatricula(String matricula);
    
}
