package com.Weg.Crud_Pedido.dto.Pedido;

import java.time.LocalDate;
import java.util.UUID;

public record PedidoResponseDto(
        UUID id,
        LocalDate dataPedido
) {

}
