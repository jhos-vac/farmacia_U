package com.uisrael.farmacia.infraestructura.persistencia.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.farmacia.infraestructura.persistencia.jpa.InventarioJpa;

public interface IInventarioJpaRepositorio extends JpaRepository<InventarioJpa, Integer> {

}
