package com.uisrael.farmacia.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.DetalleCompra;

public interface IDetalleCompraRepositorio {

	DetalleCompra guardar(DetalleCompra detalleCompra);

	Optional<DetalleCompra> buscarPorId(int id);

	List<DetalleCompra> listarTodos();

	void eliminar(int id);
}
