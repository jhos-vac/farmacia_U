package com.uisrael.farmacia.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.farmacia.dominio.entidades.Producto;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.ProductoJpa;

@Mapper(componentModel = "spring")
public interface IProductoJpaMapper {

	Producto toDomain(ProductoJpa entity);

	ProductoJpa toEntity(Producto producto);
}
