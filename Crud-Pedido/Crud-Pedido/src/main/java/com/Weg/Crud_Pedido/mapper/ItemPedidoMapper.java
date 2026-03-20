package com.Weg.Crud_Pedido.mapper;

import com.Weg.Crud_Pedido.dto.ItensPedido.ItemPedidoRequestDto;
import com.Weg.Crud_Pedido.dto.ItensPedido.ItemPedidoResponseDto;
import com.Weg.Crud_Pedido.model.ItemPedido;
import org.springframework.stereotype.Component;

@Component
public class ItemPedidoMapper {
    public ItemPedido paraEntidade(ItemPedidoRequestDto dto){
        return new ItemPedido(
                dto.nomeProduto(),
                dto.quantidade(),
                dto.precoUnidade()
        );
    }

    public ItemPedidoResponseDto paraDto(ItemPedido itemPedido){
        return new ItemPedidoResponseDto(
                itemPedido.getId(),
                itemPedido.getNomeProduto(),
                itemPedido.getQuantidade(),
                itemPedido.getPrecoUnidade()
        );
    }
}
