package com.uisrael.farmacia.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.uisrael.farmacia.dominio.entidades.Transferencia;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.TransferenciaJpa;
import com.uisrael.farmacia.dominio.entidades.Usuario;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.UsuarioJpa;

@Mapper(componentModel = "spring")
public interface ITransferenciaJpaMapper {

	Transferencia toDomain(TransferenciaJpa entity);

	TransferenciaJpa toEntity(Transferencia transferencia);

	@Mapping(target = "farmacia.responsable", ignore = true)
	Usuario toDomain(UsuarioJpa entity);

	@Mapping(target = "farmacia.responsable", ignore = true)
	UsuarioJpa toEntity(Usuario usuario);
}
