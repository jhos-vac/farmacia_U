package com.uisrael.farmacia.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.farmacia.dominio.entidades.Rol;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.RolJpa;

@Mapper(componentModel = "spring")
public interface IRolJpaMapper {

	Rol toDomain(RolJpa entity);

	RolJpa toEntity(Rol rol);
}
