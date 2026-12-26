package com.uisrael.farmacia.infraestructura.persistencia.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.farmacia.infraestructura.persistencia.jpa.LaboratorioJpa;

public interface ILaboratorioJpaRepositorio extends JpaRepository<LaboratorioJpa, Integer> {

}
