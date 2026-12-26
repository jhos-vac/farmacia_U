package com.uisrael.farmacia.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.uisrael.farmacia.dominio.entidades.DetallePedido;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.DetallePedidoJpa;
import com.uisrael.farmacia.dominio.entidades.Usuario;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.UsuarioJpa;

@Mapper(componentModel = "spring")
public interface IDetallePedidoJpaMapper {

	DetallePedido toDomain(DetallePedidoJpa entity);

	DetallePedidoJpa toEntity(DetallePedido detallePedido);

	@Mapping(target = "farmacia.responsable", ignore = true)
	Usuario toDomain(UsuarioJpa entity);

	@Mapping(target = "farmacia.responsable", ignore = true)
	UsuarioJpa toEntity(Usuario usuario);
}
