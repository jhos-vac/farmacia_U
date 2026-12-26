package com.uisrael.farmacia.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.uisrael.farmacia.dominio.entidades.DetalleTransferencia;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.DetalleTransferenciaJpa;
import com.uisrael.farmacia.dominio.entidades.Usuario;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.UsuarioJpa;

@Mapper(componentModel = "spring")
public interface IDetalleTransferenciaJpaMapper {

	DetalleTransferencia toDomain(DetalleTransferenciaJpa entity);

	DetalleTransferenciaJpa toEntity(DetalleTransferencia detalleTransferencia);

	@Mapping(target = "farmacia.responsable", ignore = true)
	Usuario toDomain(UsuarioJpa entity);

	@Mapping(target = "farmacia.responsable", ignore = true)
	UsuarioJpa toEntity(Usuario usuario);
}
