package com.uisrael.farmacia.infraestructura.persistencia.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.farmacia.infraestructura.persistencia.jpa.TransferenciaJpa;

public interface ITransferenciaJpaRepositorio extends JpaRepository<TransferenciaJpa, Integer> {

}
