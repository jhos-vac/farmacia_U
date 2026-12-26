package com.uisrael.farmacia.infraestructura.persistencia.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.farmacia.infraestructura.persistencia.jpa.CompraJpa;

public interface ICompraJpaRepositorio extends JpaRepository<CompraJpa, Integer> {

}
