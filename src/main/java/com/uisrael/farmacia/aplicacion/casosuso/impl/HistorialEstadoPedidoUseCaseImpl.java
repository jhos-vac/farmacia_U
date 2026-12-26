package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.IHistorialEstadoPedidoUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.HistorialEstadoPedido;
import com.uisrael.farmacia.dominio.repositorios.IHistorialEstadoPedidoRepositorio;

public class HistorialEstadoPedidoUseCaseImpl implements IHistorialEstadoPedidoUseCase {

	private final IHistorialEstadoPedidoRepositorio repositorio;

	public HistorialEstadoPedidoUseCaseImpl(IHistorialEstadoPedidoRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public HistorialEstadoPedido crear(HistorialEstadoPedido historialEstadoPedido) {
		return repositorio.guardar(historialEstadoPedido);
	}

	@Override
	public HistorialEstadoPedido obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("HistorialEstadoPedido", id));
	}

	@Override
	public List<HistorialEstadoPedido> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
