package com.uisrael.farmacia.infraestructura.persistencia.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.farmacia.infraestructura.persistencia.jpa.SegmentoClienteJpa;

public interface ISegmentoClienteJpaRepositorio extends JpaRepository<SegmentoClienteJpa, Integer> {

}
