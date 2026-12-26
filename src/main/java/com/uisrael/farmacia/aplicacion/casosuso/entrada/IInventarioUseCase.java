package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.Inventario;

public interface IInventarioUseCase {

	Inventario crear(Inventario inventario);

	Inventario obtenerPorId(int id);

	List<Inventario> listar();

	void eliminar(int id);
}
