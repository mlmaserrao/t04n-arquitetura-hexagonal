package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto;

import java.util.UUID;

public class PessoaResponseDTO {

    private UUID id;
    private String nomeCompleto;
    private String email;

    public PessoaResponseDTO(UUID id, String nomeCompleto, String email) {
        this.id = id;
        this.nomeCompleto = nomeCompleto;
        this.email = email;
    }

    public UUID getId() {
        return id;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public String getEmail() {
        return email;
    }
}