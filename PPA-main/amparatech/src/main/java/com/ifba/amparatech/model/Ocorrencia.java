package com.ifba.amparatech.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "ocorrencia")
public class Ocorrencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ocorrencia")
    private int id_ocorrencia;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @Column(name = "data_hora")
    private LocalDateTime data_hora;

    @Enumerated(EnumType.STRING)
    private TipoOcorrencia tipo;

    @ManyToOne
    @JoinColumn(name = "id_ronda")
    private Ronda ronda;
}