package com.uisrael.farmacia.infraestructura.persistencia.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.farmacia.infraestructura.persistencia.jpa.ProductoJpa;

public interface IProductoJpaRepositorio extends JpaRepository<ProductoJpa, Integer> {

}
