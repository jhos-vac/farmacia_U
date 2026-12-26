package com.uisrael.farmacia.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.uisrael.farmacia.dominio.entidades.Ruta;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.RutaJpa;
import com.uisrael.farmacia.dominio.entidades.Usuario;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.UsuarioJpa;

@Mapper(componentModel = "spring")
public interface IRutaJpaMapper {

	Ruta toDomain(RutaJpa entity);

	RutaJpa toEntity(Ruta ruta);

	@Mapping(target = "farmacia.responsable", ignore = true)
	Usuario toDomain(UsuarioJpa entity);

	@Mapping(target = "farmacia.responsable", ignore = true)
	UsuarioJpa toEntity(Usuario usuario);
}
