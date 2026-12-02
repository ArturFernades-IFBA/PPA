package com.ifba.amparatech.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Agressor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_agressor;

    @Column(length = 200)
    private String nome;

    @Column(length = 11, columnDefinition = "CHAR(11)")
    private String cpf;

    @Column(length = 200)
    private String endereco;

    @Column(length = 15)
    private String telefone;

    @Column(length = 500)
    private String historico_judicial;
}