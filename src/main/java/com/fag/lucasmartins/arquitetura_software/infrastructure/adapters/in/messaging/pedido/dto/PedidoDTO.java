package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.dto;

import java.time.OffsetDateTime;
import java.util.List;

public class PedidoDTO {

  private String cep;
  private Integer idCliente;
  private List<ItemPedidoDTO> itensPedido;
  private String origem;
  private OffsetDateTime ocorridoEm;

  public String getCep() { return cep; }

  public void setCep(String cep) { this.cep = cep; }

  public Integer getIdCliente() { return idCliente; }

  public void setIdCliente(Integer idCliente) { this.idCliente = idCliente; }

  public List<ItemPedidoDTO> getItensPedido() { return itensPedido; }

  public void setItensPedido(List<ItemPedidoDTO> itensPedido) {
    this.itensPedido = itensPedido;
  }

  public String getOrigem() { return origem; }

  public void setOrigem(String origem) { this.origem = origem; }

  public OffsetDateTime getOcorridoEm() { return ocorridoEm; }

  public void setOcorridoEm(OffsetDateTime ocorridoEm) {
    this.ocorridoEm = ocorridoEm;
  }

  public static class ItemPedidoDTO {

    private Integer sku;
    private Integer quantidade;

    public Integer getSku() { return sku; }

    public void setSku(Integer sku) { this.sku = sku; }

    public Integer getQuantidade() { return quantidade; }

    public void setQuantidade(Integer quantidade) {
      this.quantidade = quantidade;
    }
  }
}