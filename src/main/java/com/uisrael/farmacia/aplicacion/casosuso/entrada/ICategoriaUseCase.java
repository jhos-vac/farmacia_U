package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.Categoria;

public interface ICategoriaUseCase {

	Categoria crear(Categoria categoria);

	Categoria obtenerPorId(int id);

	List<Categoria> listar();

	void eliminar(int id);
}
