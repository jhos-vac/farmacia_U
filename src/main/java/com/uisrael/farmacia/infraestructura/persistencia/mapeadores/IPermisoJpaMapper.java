package com.uisrael.farmacia.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.farmacia.dominio.entidades.Permiso;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.PermisoJpa;

@Mapper(componentModel = "spring")
public interface IPermisoJpaMapper {

	Permiso toDomain(PermisoJpa entity);

	PermisoJpa toEntity(Permiso permiso);
}
