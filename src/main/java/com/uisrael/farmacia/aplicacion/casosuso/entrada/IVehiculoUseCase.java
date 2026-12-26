package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.Vehiculo;

public interface IVehiculoUseCase {

	Vehiculo crear(Vehiculo vehiculo);

	Vehiculo obtenerPorId(int id);

	List<Vehiculo> listar();

	void eliminar(int id);
}
