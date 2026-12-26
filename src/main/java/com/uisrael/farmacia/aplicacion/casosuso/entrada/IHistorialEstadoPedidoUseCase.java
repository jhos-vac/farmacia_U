package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.HistorialEstadoPedido;

public interface IHistorialEstadoPedidoUseCase {

	HistorialEstadoPedido crear(HistorialEstadoPedido historialEstadoPedido);

	HistorialEstadoPedido obtenerPorId(int id);

	List<HistorialEstadoPedido> listar();

	void eliminar(int id);
}
