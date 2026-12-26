package com.uisrael.farmacia.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.uisrael.farmacia.dominio.entidades.MovimientoInventario;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.MovimientoInventarioJpa;
import com.uisrael.farmacia.dominio.entidades.Usuario;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.UsuarioJpa;

@Mapper(componentModel = "spring")
public interface IMovimientoInventarioJpaMapper {

	MovimientoInventario toDomain(MovimientoInventarioJpa entity);

	MovimientoInventarioJpa toEntity(MovimientoInventario movimientoInventario);

	@Mapping(target = "farmacia.responsable", ignore = true)
	Usuario toDomain(UsuarioJpa entity);

	@Mapping(target = "farmacia.responsable", ignore = true)
	UsuarioJpa toEntity(Usuario usuario);
}
