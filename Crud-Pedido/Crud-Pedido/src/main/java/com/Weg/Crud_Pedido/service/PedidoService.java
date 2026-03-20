package com.Weg.Crud_Pedido.service;

import com.Weg.Crud_Pedido.dto.Pedido.PedidoRequestDto;
import com.Weg.Crud_Pedido.dto.Pedido.PedidoResponseDto;
import com.Weg.Crud_Pedido.mapper.PedidoMapper;
import com.Weg.Crud_Pedido.model.Pedido;
import com.Weg.Crud_Pedido.repository.PedidoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class PedidoService {

    private final PedidoRepository repository;
    private final PedidoMapper mapper;

    public PedidoResponseDto salvar (PedidoRequestDto dto){
        Pedido pedido = new Pedido();

        pedido.setDataPedido(dto.dataPedido());

        return mapper.paraDto(repository.save(pedido));
    }

    public List<PedidoResponseDto> listarTodos (){
        return repository.findAll()
                .stream()
                .map(mapper::paraDto)
                .toList();
    }

    public PedidoResponseDto listarPorId(UUID id){
        Pedido pedido = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lista de Pedidos Não encontrado"));
        return mapper.paraDto(pedido);
    }

    public PedidoResponseDto AtualizarPedidos (PedidoRequestDto dto , UUID id){
        Pedido pedido = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        pedido.setDataPedido(dto.dataPedido());

        return mapper.paraDto(pedido);

    }

    public void deletar (UUID id){
        repository.deleteById(id);
    }


}
