package com.ifba.amparatech.controller;

import jakarta.validation.constraints.*;

public class PessoaRequest {
    @NotBlank @Size(max = 100)
    private String nome;

    @NotNull @Pattern(regexp = "[0-9]{11}")
    private String cpf;

    @NotBlank @Size(max = 200)
    private String endereco;

    @NotNull @Pattern(regexp = "[0-9]{10,11}")
    private String telefone;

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
}
