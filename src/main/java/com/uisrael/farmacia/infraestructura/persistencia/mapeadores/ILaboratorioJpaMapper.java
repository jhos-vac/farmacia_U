package com.uisrael.farmacia.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.farmacia.dominio.entidades.Laboratorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.LaboratorioJpa;

@Mapper(componentModel = "spring")
public interface ILaboratorioJpaMapper {

	Laboratorio toDomain(LaboratorioJpa entity);

	LaboratorioJpa toEntity(Laboratorio laboratorio);
}
