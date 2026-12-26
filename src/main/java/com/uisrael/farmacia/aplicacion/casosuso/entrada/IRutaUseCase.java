package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.Ruta;

public interface IRutaUseCase {

	Ruta crear(Ruta ruta);

	Ruta obtenerPorId(int id);

	List<Ruta> listar();

	void eliminar(int id);
}
