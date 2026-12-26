package com.uisrael.farmacia.infraestructura.persistencia.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.farmacia.infraestructura.persistencia.jpa.MovimientoInventarioJpa;

public interface IMovimientoInventarioJpaRepositorio extends JpaRepository<MovimientoInventarioJpa, Integer> {

}
