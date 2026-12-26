package com.uisrael.farmacia.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.farmacia.dominio.entidades.Zona;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.ZonaJpa;

@Mapper(componentModel = "spring")
public interface IZonaJpaMapper {

	Zona toDomain(ZonaJpa entity);

	ZonaJpa toEntity(Zona zona);
}
