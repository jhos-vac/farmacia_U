package com.uisrael.farmacia.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.uisrael.farmacia.dominio.entidades.HistorialEstadoPedido;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.HistorialEstadoPedidoJpa;
import com.uisrael.farmacia.dominio.entidades.Usuario;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.UsuarioJpa;

@Mapper(componentModel = "spring")
public interface IHistorialEstadoPedidoJpaMapper {

	HistorialEstadoPedido toDomain(HistorialEstadoPedidoJpa entity);

	HistorialEstadoPedidoJpa toEntity(HistorialEstadoPedido historialEstadoPedido);

	@Mapping(target = "farmacia.responsable", ignore = true)
	Usuario toDomain(UsuarioJpa entity);

	@Mapping(target = "farmacia.responsable", ignore = true)
	UsuarioJpa toEntity(Usuario usuario);
}
