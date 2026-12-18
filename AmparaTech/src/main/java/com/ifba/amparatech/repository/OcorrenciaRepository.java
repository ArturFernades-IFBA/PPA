package com.ifba.amparatech.repository;
import com.ifba.amparatech.model.Ocorrencia;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OcorrenciaRepository extends JpaRepository<Ocorrencia, Integer> {
    java.util.List<Ocorrencia> findByRonda(com.ifba.amparatech.model.Ronda ronda);
}
