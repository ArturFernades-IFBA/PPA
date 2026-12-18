package com.ifba.amparatech.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Vitima {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_vitima;

    @Column(length = 100)
    private String nome;

    @Column(length = 11, unique = true, nullable = false)
    private String cpf;

    @Column(length = 200)
    private String endereco;

    @Column(length = 15)
    private String telefone;

    @Column(length = 100)
    private String contato_emergencia;

    public int getId_vitima() {
        return id_vitima;
    }

    public void setId_vitima(int id_vitima) {
        this.id_vitima = id_vitima;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getContato_emergencia() {
        return contato_emergencia;
    }

    public void setContato_emergencia(String contato_emergencia) {
        this.contato_emergencia = contato_emergencia;
    }
}
