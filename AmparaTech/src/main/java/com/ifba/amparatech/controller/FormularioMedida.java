package com.ifba.amparatech.controller;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class FormularioMedida {
    @Positive
    private int vitima;

    @Positive
    private int agressor;

    @NotBlank @Size(max = 100)
    private String tipo;

    @NotNull
    private LocalDate inicio;

    @NotNull
    private LocalDate fim;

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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDate getInicio() {
        return inicio;
    }

    public void setInicio(LocalDate inicio) {
        this.inicio = inicio;
    }

    public LocalDate getFim() {
        return fim;
    }

    public void setFim(LocalDate fim) {
        this.fim = fim;
    }
}
