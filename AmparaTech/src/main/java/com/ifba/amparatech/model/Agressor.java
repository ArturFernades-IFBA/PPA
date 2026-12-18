package com.ifba.amparatech.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Agressor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_agressor;

    @Column(length = 200)
    private String nome;

    @Column(length = 11, unique = true, nullable = false)
    private String cpf;

    @Column(length = 200)
    private String endereco;

    @Column(length = 15)
    private String telefone;

    @Column(length = 500)
    private String historico_judicial;

    public int getId_agressor() {
        return id_agressor;
    }

    public void setId_agressor(int id_agressor) {
        this.id_agressor = id_agressor;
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

    public String getHistorico_judicial() {
        return historico_judicial;
    }

    public void setHistorico_judicial(String historico_judicial) {
        this.historico_judicial = historico_judicial;
    }
}
