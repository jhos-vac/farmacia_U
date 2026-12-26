package com.uisrael.farmacia.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.HistorialEstadoPedido;

public interface IHistorialEstadoPedidoRepositorio {

	HistorialEstadoPedido guardar(HistorialEstadoPedido historialEstadoPedido);

	Optional<HistorialEstadoPedido> buscarPorId(int id);

	List<HistorialEstadoPedido> listarTodos();

	void eliminar(int id);
}
