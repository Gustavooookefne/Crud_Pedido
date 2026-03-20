package com.Weg.Crud_Pedido.service;

import com.Weg.Crud_Pedido.dto.ItensPedido.ItemPedidoRequestDto;
import com.Weg.Crud_Pedido.dto.ItensPedido.ItemPedidoResponseDto;
import com.Weg.Crud_Pedido.mapper.ItemPedidoMapper;
import com.Weg.Crud_Pedido.model.ItemPedido;
import com.Weg.Crud_Pedido.model.Pedido;
import com.Weg.Crud_Pedido.repository.ItemPedidoRepository;
import com.Weg.Crud_Pedido.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ItemPedidoService {
    private final ItemPedidoRepository repository;
    private final ItemPedidoMapper itemPedidoMapper;
    private final PedidoRepository pedidoRepository;

    public ItemPedidoResponseDto salvar(ItemPedidoRequestDto requestDto){
        Pedido pedido = pedidoRepository.findById(requestDto.idPedido())
                .orElseThrow(() -> new RuntimeException("Pedido não existe"));

        ItemPedido itemPedido = itemPedidoMapper.paraEntidade(requestDto);

        itemPedido.setPedido(pedido);

        return itemPedidoMapper.paraDto(
                repository.save(itemPedido));
    }
}
