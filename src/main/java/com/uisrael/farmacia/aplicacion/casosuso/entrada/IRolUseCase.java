package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.Rol;

public interface IRolUseCase {

	Rol crear(Rol rol);

	Rol obtenerPorId(int id);

	List<Rol> listar();

	void eliminar(int id);
}
