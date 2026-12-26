package com.uisrael.farmacia.infraestructura.persistencia.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.farmacia.infraestructura.persistencia.jpa.HistorialEstadoPedidoJpa;

public interface IHistorialEstadoPedidoJpaRepositorio extends JpaRepository<HistorialEstadoPedidoJpa, Integer> {

}
