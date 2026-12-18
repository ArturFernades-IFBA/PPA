package com.ifba.amparatech.model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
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

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_vitima", nullable = false)
    private Vitima vitima;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_agressor", nullable = false)
    private Agressor agressor;

    public int getId_medida() {
        return id_medida;
    }

    public void setId_medida(int id_medida) {
        this.id_medida = id_medida;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDate getData_inicio() {
        return data_inicio;
    }

    public void setData_inicio(LocalDate data_inicio) {
        this.data_inicio = data_inicio;
    }

    public LocalDate getData_fim() {
        return data_fim;
    }

    public void setData_fim(LocalDate data_fim) {
        this.data_fim = data_fim;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @JsonIgnore
    public Vitima getVitima() {
        return vitima;
    }

    public void setVitima(Vitima vitima) {
        this.vitima = vitima;
    }

    @JsonIgnore
    public Agressor getAgressor() {
        return agressor;
    }

    public void setAgressor(Agressor agressor) {
        this.agressor = agressor;
    }

    public int getId_vitima() {
        return vitima.getId_vitima();
    }

    public int getId_agressor() {
        return agressor.getId_agressor();
    }
}
