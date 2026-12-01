package com.ifba.amparatech.model;

import java.io.DataInput;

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
    private int id;
    private String tipo;
    private DataInput data_inicio;
    private DataInput data_fim;
    private String status;


}
