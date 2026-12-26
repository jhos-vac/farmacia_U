package com.uisrael.farmacia.infraestructura.persistencia.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.farmacia.infraestructura.persistencia.jpa.PermisoJpa;

public interface IPermisoJpaRepositorio extends JpaRepository<PermisoJpa, Integer> {

}
