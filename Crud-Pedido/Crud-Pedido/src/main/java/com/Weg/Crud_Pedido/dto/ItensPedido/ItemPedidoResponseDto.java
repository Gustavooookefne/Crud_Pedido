package com.Weg.Crud_Pedido.dto.ItensPedido;

public record ItemPedidoResponseDto (
        Long id,
        String nomeProduto,
        Integer quantidade,
        Double precoUnidade
){
}
