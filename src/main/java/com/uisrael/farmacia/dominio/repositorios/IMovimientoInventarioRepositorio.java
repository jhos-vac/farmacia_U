package com.uisrael.farmacia.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.MovimientoInventario;

public interface IMovimientoInventarioRepositorio {

	MovimientoInventario guardar(MovimientoInventario movimientoInventario);

	Optional<MovimientoInventario> buscarPorId(int id);

	List<MovimientoInventario> listarTodos();

	void eliminar(int id);
}
