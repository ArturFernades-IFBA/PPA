package com.ifba.amparatech.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Medida_protetiva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_medida;

    @Column(length = 100)
    private String tipo;

    @Column
    private LocalDate data_inicio;

    @Column
    private LocalDate data_fim;

    @Column(length = 20)
    private String status;

    @Column
    private int id_vitima;

    @Column
    private int id_agressor;
}
