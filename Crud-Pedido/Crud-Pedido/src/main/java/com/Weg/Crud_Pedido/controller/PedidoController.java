package com.Weg.Crud_Pedido.controller;

import com.Weg.Crud_Pedido.dto.Pedido.PedidoRequestDto;
import com.Weg.Crud_Pedido.dto.Pedido.PedidoResponseDto;
import com.Weg.Crud_Pedido.service.PedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/pedido")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PutMapping
    public PedidoResponseDto salvar(@RequestBody PedidoRequestDto pedidoRequest){
        return pedidoService.salvar(pedidoRequest);
    }

    @GetMapping
    public List<PedidoResponseDto> listarTodos (){
        return pedidoService.listarTodos();
    }

    @GetMapping("/{id}")
    public PedidoResponseDto listarPorId(UUID id){
        return pedidoService.listarPorId(id);
    }

    @PutMapping("/{id}")
    public PedidoResponseDto atualizar(PedidoRequestDto pedidoRequestDto, UUID id){
        return pedidoService.AtualizarPedidos(pedidoRequestDto, id);
    }

    @DeleteMapping("/{id}")
    public void deletar(UUID id){
        pedidoService.deletar(id);
    }

}
