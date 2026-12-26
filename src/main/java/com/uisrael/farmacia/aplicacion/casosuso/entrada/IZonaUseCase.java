package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.Zona;

public interface IZonaUseCase {

	Zona crear(Zona zona);

	Zona obtenerPorId(int id);

	List<Zona> listar();

	void eliminar(int id);
}
