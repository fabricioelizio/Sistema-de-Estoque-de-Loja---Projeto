package com.frentedecaixa.model;

import java.time.LocalDate;

public class Cliente extends Usuario {

    private LocalDate dataCadastro;

    public Cliente() {}

    public Cliente(String nome, String cpf, String email, LocalDate dataCadastro) {
        super(nome, cpf, email);
        this.dataCadastro = dataCadastro;
    }

    public LocalDate getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDate dataCadastro) { this.dataCadastro = dataCadastro; }
}
