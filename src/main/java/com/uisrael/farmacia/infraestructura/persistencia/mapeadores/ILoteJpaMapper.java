package com.uisrael.farmacia.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.farmacia.dominio.entidades.Lote;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.LoteJpa;

@Mapper(componentModel = "spring")
public interface ILoteJpaMapper {

	Lote toDomain(LoteJpa entity);

	LoteJpa toEntity(Lote lote);
}
