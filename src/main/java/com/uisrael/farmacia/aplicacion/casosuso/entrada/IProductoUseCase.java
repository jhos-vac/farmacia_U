package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.Producto;

public interface IProductoUseCase {

	Producto crear(Producto producto);

	Producto obtenerPorId(int id);

	List<Producto> listar();

	void eliminar(int id);
}
