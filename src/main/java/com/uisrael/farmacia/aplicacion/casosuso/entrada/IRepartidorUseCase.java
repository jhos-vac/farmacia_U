package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.Repartidor;

public interface IRepartidorUseCase {

	Repartidor crear(Repartidor repartidor);

	Repartidor obtenerPorId(int id);

	List<Repartidor> listar();

	void eliminar(int id);
}
