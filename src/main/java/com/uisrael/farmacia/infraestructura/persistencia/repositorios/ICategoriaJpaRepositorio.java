package com.uisrael.farmacia.infraestructura.persistencia.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.farmacia.infraestructura.persistencia.jpa.CategoriaJpa;

public interface ICategoriaJpaRepositorio extends JpaRepository<CategoriaJpa, Integer> {

}
