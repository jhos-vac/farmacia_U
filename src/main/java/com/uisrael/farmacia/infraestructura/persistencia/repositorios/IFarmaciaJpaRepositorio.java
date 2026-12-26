package com.uisrael.farmacia.infraestructura.persistencia.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.farmacia.infraestructura.persistencia.jpa.FarmaciaJpa;

public interface IFarmaciaJpaRepositorio extends JpaRepository<FarmaciaJpa, Integer> {

}
