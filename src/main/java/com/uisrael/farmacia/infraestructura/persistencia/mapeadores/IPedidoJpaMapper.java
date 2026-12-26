package com.uisrael.farmacia.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.uisrael.farmacia.dominio.entidades.Pedido;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.PedidoJpa;
import com.uisrael.farmacia.dominio.entidades.Usuario;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.UsuarioJpa;

@Mapper(componentModel = "spring")
public interface IPedidoJpaMapper {

	Pedido toDomain(PedidoJpa entity);

	PedidoJpa toEntity(Pedido pedido);

	@Mapping(target = "farmacia.responsable", ignore = true)
	Usuario toDomain(UsuarioJpa entity);

	@Mapping(target = "farmacia.responsable", ignore = true)
	UsuarioJpa toEntity(Usuario usuario);
}
