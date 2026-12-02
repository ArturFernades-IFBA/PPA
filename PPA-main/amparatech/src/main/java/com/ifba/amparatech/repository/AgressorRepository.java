package com.ifba.amparatech.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ifba.amparatech.model.Agressor;

public interface AgressorRepository extends JpaRepository<Agressor, Long> {
    
}
