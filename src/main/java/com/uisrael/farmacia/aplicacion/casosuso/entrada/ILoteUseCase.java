package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.Lote;

public interface ILoteUseCase {

	Lote crear(Lote lote);

	Lote obtenerPorId(int id);

	List<Lote> listar();

	void eliminar(int id);
}
