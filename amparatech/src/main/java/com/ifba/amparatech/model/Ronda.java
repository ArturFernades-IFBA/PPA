package com.ifba.amparatech.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

    @Entity
    @Data

public class Ronda {
    @Id
    @GeneratedValue

    private int id;
    private String data_hora;
    private String local;
    private String situacao;
    private String observacoes;
}
