package com.Weg.Crud_Pedido.dto.ItensPedido;

import java.util.UUID;

public record ItemPedidoRequestDto (
        String nomeProduto,
        Integer quantidade,
        Double precoUnidade,
        UUID idPedido
){
}
