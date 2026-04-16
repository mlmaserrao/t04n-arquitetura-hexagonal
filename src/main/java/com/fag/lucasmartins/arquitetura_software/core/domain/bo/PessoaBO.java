package com.fag.lucasmartins.arquitetura_software.core.domain.bo;

import com.fag.lucasmartins.arquitetura_software.core.domain.exceptions.DomainException;

import java.time.LocalDate;
import java.time.Period;
import java.util.UUID;

public class PessoaBO {

    private UUID id;
    private String nomeCompleto;
    private String cpf;
    private LocalDate dataNascimento;
    private String email;
    private String telefone;

    public PessoaBO(String nomeCompleto,
                    String cpf,
                    LocalDate dataNascimento,
                    String email,
                    String telefone) {

        validar(nomeCompleto, cpf, dataNascimento, email, telefone);

        this.id = UUID.randomUUID();
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.telefone = telefone;
    }

    public PessoaBO(UUID id,
                    String nomeCompleto,
                    String cpf,
                    LocalDate dataNascimento,
                    String email,
                    String telefone) {

        validar(nomeCompleto, cpf, dataNascimento, email, telefone);

        this.id = id;
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.telefone = telefone;
    }

    private void validar(String nomeCompleto,
                         String cpf,
                         LocalDate dataNascimento,
                         String email,
                         String telefone) {

        if (nomeCompleto == null || nomeCompleto.isBlank()) {
            throw new DomainException("Nome completo é obrigatório");
        }

        if (cpf == null || cpf.length() != 11) {
            throw new DomainException("CPF deve ter 11 caracteres");
        }

        if (telefone == null || telefone.length() != 11) {
            throw new DomainException("Telefone deve ter 11 caracteres");
        }

        if (email == null || !email.contains("@")) {
            throw new DomainException("Email inválido");
        }

        if (dataNascimento == null ||
            Period.between(dataNascimento, LocalDate.now()).getYears() < 18) {
            throw new DomainException("Pessoa deve ser maior de 18 anos");
        }
    }

    public UUID getId() {
        return id;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public String getCpf() {
        return cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }
}