package com.ifba.amparatech.model;


import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "agente")
public class Agente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_agente;
    @Column(name = "nome", length = 100)
    private String nome;
    
}
