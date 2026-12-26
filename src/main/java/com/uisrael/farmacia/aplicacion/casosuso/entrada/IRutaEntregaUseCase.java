package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.RutaEntrega;

public interface IRutaEntregaUseCase {

	RutaEntrega crear(RutaEntrega rutaEntrega);

	RutaEntrega obtenerPorId(int id);

	List<RutaEntrega> listar();

	void eliminar(int id);
}
