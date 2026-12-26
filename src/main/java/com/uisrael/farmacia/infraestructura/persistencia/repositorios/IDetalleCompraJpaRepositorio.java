package com.uisrael.farmacia.infraestructura.persistencia.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.farmacia.infraestructura.persistencia.jpa.DetalleCompraJpa;

public interface IDetalleCompraJpaRepositorio extends JpaRepository<DetalleCompraJpa, Integer> {

}
