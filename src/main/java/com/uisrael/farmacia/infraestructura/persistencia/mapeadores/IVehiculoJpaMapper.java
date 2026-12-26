package com.uisrael.farmacia.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.farmacia.dominio.entidades.Vehiculo;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.VehiculoJpa;

@Mapper(componentModel = "spring")
public interface IVehiculoJpaMapper {

	Vehiculo toDomain(VehiculoJpa entity);

	VehiculoJpa toEntity(Vehiculo vehiculo);
}
