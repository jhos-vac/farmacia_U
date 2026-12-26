package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.MovimientoInventario;

public interface IMovimientoInventarioUseCase {

	MovimientoInventario crear(MovimientoInventario movimientoInventario);

	MovimientoInventario obtenerPorId(int id);

	List<MovimientoInventario> listar();

	void eliminar(int id);
}
