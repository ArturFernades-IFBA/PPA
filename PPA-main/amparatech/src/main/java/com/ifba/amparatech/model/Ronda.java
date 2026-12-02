package com.ifba.amparatech.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Ronda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_ronda;

    @Column
    private LocalDateTime data_hora;

    @Column(length = 200)
    private String local;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Situacao situacao;

    @Column(length = 500)
    private String observacoes;

    @Column
    private int id_vitima;

    @Column
    private int id_agente;
}