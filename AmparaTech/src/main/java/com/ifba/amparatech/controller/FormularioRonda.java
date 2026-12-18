package com.ifba.amparatech.controller;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import com.ifba.amparatech.model.TipoOcorrencia;

public class FormularioRonda {
    @Positive
    private int vitima;

    @Positive
    private int agressor;

    @NotNull
    private LocalDateTime data;

    @NotBlank @Size(max = 200)
    private String local;

    @NotBlank @Size(max = 100)
    private String bairro;

    @NotNull
    private TipoOcorrencia tipo;

    @NotNull @Size(max = 500)
    private String observacoes;

    @Positive
    private int agente;

    public int getAgente() {
        return agente;
    }

    public void setAgente(int agente) {
        this.agente = agente;
    }

    public int getVitima() {
        return vitima;
    }

    public void setVitima(int vitima) {
        this.vitima = vitima;
    }

    public int getAgressor() {
        return agressor;
    }

    public void setAgressor(int agressor) {
        this.agressor = agressor;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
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

    public TipoOcorrencia getTipo() {
        return tipo;
    }

    public void setTipo(TipoOcorrencia tipo) {
        this.tipo = tipo;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}
