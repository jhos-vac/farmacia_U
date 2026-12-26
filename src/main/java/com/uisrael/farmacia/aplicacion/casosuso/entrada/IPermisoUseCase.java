package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.Permiso;

public interface IPermisoUseCase {

	Permiso crear(Permiso permiso);

	Permiso obtenerPorId(int id);

	List<Permiso> listar();

	void eliminar(int id);
}
