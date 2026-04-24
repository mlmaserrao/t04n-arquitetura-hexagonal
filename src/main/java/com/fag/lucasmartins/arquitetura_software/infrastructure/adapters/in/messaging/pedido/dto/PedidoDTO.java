package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.dto;

public class PedidoDTO {

    private String cep;
    
    private Integer produtoId;
    
    private Integer quantidade;
    
    private String origin;
    
    private String userId;
    
    private String ocurredAt;

    public String getCep() {
        return cep;
    }

    public Integer getProdutoId() {
        return produtoId;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public String getOrigin() {
        return origin;
    }

    public String getUserId() {
        return userId;
    }

    public String getOcurredAt() {
        return ocurredAt;
    }

    public String setCep() {
        return cep;
    }

    public Integer setProdutoId() {
        return produtoId;
    }

    public Integer setQuantidade() {
        return quantidade;
    }

    public String setOrigin() {
        return origin;
    }

    public String setUserId() {
        return userId;
    }

    public String setOcurredAt() {
        return ocurredAt;
    }
}