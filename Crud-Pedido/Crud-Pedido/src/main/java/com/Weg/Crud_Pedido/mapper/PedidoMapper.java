package com.Weg.Crud_Pedido.mapper;

import com.Weg.Crud_Pedido.dto.Pedido.PedidoRequestDto;
import com.Weg.Crud_Pedido.dto.Pedido.PedidoResponseDto;
import com.Weg.Crud_Pedido.model.Pedido;
import org.springframework.stereotype.Component;

@Component
public class PedidoMapper{

    public Pedido paraEntidades(PedidoRequestDto pedidoRequest){

        return new Pedido(
                pedidoRequest.dataPedido()
        );
    }

    public PedidoResponseDto paraDto(Pedido pedido){

        return new PedidoResponseDto(
                pedido.getId(),
                pedido.getDataPedido()
        );
    }
}
