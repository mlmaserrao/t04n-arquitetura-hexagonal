package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.mapper;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoProdutoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.ProdutoBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.dto.PedidoDTO;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class PedidoDTOMapper {

  public static PedidoBO toBO(PedidoDTO dto) {
    if (dto == null)
      return null;

    PedidoBO pedido = new PedidoBO();

    pedido.setId(UUID.randomUUID());
    pedido.setCep(dto.getCep());

    PessoaBO pessoa = new PessoaBO();
    pessoa.setId(dto.getIdCliente());
    pedido.setPessoa(pessoa);

    List<PedidoProdutoBO> itens =
        dto.getItensPedido() == null
            ? List.of()
            : dto.getItensPedido()
                  .stream()
                  .map(itemDTO -> {
                    PedidoProdutoBO item = new PedidoProdutoBO();

                    ProdutoBO produto = new ProdutoBO();
                    produto.setId(itemDTO.getSku());

                    item.setProduto(produto);
                    item.setQuantidade(itemDTO.getQuantidade());

                    return item;
                  })
                  .collect(Collectors.toList());

    pedido.setItens(itens);

    return pedido;
  }

  public static PedidoDTO toDTO(PedidoBO bo) {
    if (bo == null)
      return null;

    PedidoDTO dto = new PedidoDTO();

    dto.setCep(bo.getCep());

    if (bo.getPessoa() != null) {
      dto.setIdCliente(bo.getPessoa().getId());
    }

    List<PedidoDTO.ItemPedidoDTO> itensDTO =
        bo.getItens() == null
            ? List.of()
            : bo.getItens()
                  .stream()
                  .map(itemBO -> {
                    PedidoDTO.ItemPedidoDTO itemDTO =
                        new PedidoDTO.ItemPedidoDTO();
                    if (itemBO.getProduto() != null) {
                      itemDTO.setSku(itemBO.getProduto().getId());
                    }
                    itemDTO.setQuantidade(itemBO.getQuantidade());
                    return itemDTO;
                  })
                  .collect(Collectors.toList());

    dto.setItensPedido(itensDTO);
    dto.setOrigem("BO");
    dto.setOcorridoEm(null);

    return dto;
  }
}