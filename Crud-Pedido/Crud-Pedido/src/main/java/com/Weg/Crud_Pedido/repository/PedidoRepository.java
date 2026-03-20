package com.Weg.Crud_Pedido.repository;


import com.Weg.Crud_Pedido.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PedidoRepository extends JpaRepository<Pedido, UUID> {

}
