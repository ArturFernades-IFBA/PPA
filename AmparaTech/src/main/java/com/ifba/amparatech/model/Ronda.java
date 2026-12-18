package com.ifba.amparatech.model;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Ronda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_ronda;

    @Column
    private LocalDateTime data_hora;

    @Column(length = 200)
    private String local;
    @Column(length = 100)
    private String bairro;
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_agressor", nullable = false)
    private Agressor agressor;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Situacao situacao;

    @Column(length = 500)
    private String observacoes;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_vitima", nullable = false)
    private Vitima vitima;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_agente", nullable = false)
    private Agente agente;

    public int getId_ronda() {
        return id_ronda;
    }

    public void setId_ronda(int id_ronda) {
        this.id_ronda = id_ronda;
    }

    public LocalDateTime getData_hora() {
        return data_hora;
    }

    public void setData_hora(LocalDateTime data_hora) {
        this.data_hora = data_hora;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    @JsonIgnore
    public Agressor getAgressor() {
        return agressor;
    }

    public void setAgressor(Agressor agressor) {
        this.agressor = agressor;
    }

    public Situacao getSituacao() {
        return situacao;
    }

    public void setSituacao(Situacao situacao) {
        this.situacao = situacao;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    @JsonIgnore
    public Vitima getVitima() {
        return vitima;
    }

    public void setVitima(Vitima vitima) {
        this.vitima = vitima;
    }

    @JsonIgnore
    public Agente getAgente() {
        return agente;
    }

    public void setAgente(Agente agente) {
        this.agente = agente;
    }

    public int getId_vitima() {
        return vitima.getId_vitima();
    }

    public int getId_agressor() {
        return agressor.getId_agressor();
    }

    public int getId_agente() {
        return agente.getId_agente();
    }
}
