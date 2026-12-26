package com.uisrael.farmacia.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.farmacia.dominio.entidades.SegmentoCliente;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.SegmentoClienteJpa;

@Mapper(componentModel = "spring")
public interface ISegmentoClienteJpaMapper {

	SegmentoCliente toDomain(SegmentoClienteJpa entity);

	SegmentoClienteJpa toEntity(SegmentoCliente segmentoCliente);
}
