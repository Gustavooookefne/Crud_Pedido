package com.Weg.Crud_Pedido.controller;

import com.Weg.Crud_Pedido.dto.ItensPedido.ItemPedidoRequestDto;
import com.Weg.Crud_Pedido.dto.ItensPedido.ItemPedidoResponseDto;
import com.Weg.Crud_Pedido.service.ItemPedidoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/itens")
public class ItemPedidoController {

    private final ItemPedidoService service;

    public ItemPedidoController(ItemPedidoService service) {
        this.service = service;
    }

    @PostMapping
    public ItemPedidoResponseDto salvar(@RequestBody ItemPedidoRequestDto requestDto){
        return service.salvar(requestDto);
    }
}
