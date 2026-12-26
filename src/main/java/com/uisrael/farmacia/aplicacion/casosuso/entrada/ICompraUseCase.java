package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.Compra;

public interface ICompraUseCase {

	Compra crear(Compra compra);

	Compra obtenerPorId(int id);

	List<Compra> listar();

	void eliminar(int id);
}
