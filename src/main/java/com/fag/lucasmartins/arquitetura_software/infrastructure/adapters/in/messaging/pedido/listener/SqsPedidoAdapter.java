package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.listener;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.service.PedidoServicePort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.dto.PedidoDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.mapper.PedidoDTOMapper;
import io.awspring.cloud.sqs.annotation.SqsListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


@Component
public class SqsPedidoAdapter {

  private static final Logger log =
      LoggerFactory.getLogger(SqsPedidoAdapter.class);

  private final PedidoServicePort pedidoServicePort;

  public SqsPedidoAdapter(PedidoServicePort pedidoServicePort) {
    this.pedidoServicePort = pedidoServicePort;
  }

  @SqsListener("${queue.order-events}")
  public void listen(PedidoDTO dto) {
    try {
      if (dto == null) {
        log.error("Mensagem recebida é nula");
        return;
      }

      log.info("Mensagem recebida para cliente {}", dto.getIdCliente());

      if (dto.getIdCliente() == null) {
        log.error("Mensagem inválida: idCliente é null");
        return;
      }

      if (dto.getItensPedido() == null || dto.getItensPedido().isEmpty()) {
        log.error("Mensagem inválida: itensPedido vazio");
        return;
      }

      PedidoBO pedidoBO = PedidoDTOMapper.toBO(dto);
      pedidoServicePort.criarPedido(pedidoBO);

      log.info("Pedido processado com sucesso para cliente {}",
               dto.getIdCliente());

    } catch (Exception e) {
      log.error("Erro ao processar pedido para cliente {}",
                dto != null ? dto.getIdCliente() : "desconhecido", e);
    }
  }
}