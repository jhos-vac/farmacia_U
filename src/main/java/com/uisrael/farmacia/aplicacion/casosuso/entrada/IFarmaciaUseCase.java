package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.Farmacia;

public interface IFarmaciaUseCase {

	Farmacia crear(Farmacia farmacia);

	Farmacia obtenerPorId(int id);

	List<Farmacia> listar();

	void eliminar(int id);
}
