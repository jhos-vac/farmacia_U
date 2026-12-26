package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.IDetallePedidoUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.DetallePedido;
import com.uisrael.farmacia.dominio.repositorios.IDetallePedidoRepositorio;

public class DetallePedidoUseCaseImpl implements IDetallePedidoUseCase {

	private final IDetallePedidoRepositorio repositorio;

	public DetallePedidoUseCaseImpl(IDetallePedidoRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public DetallePedido crear(DetallePedido detallePedido) {
		return repositorio.guardar(detallePedido);
	}

	@Override
	public DetallePedido obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("DetallePedido", id));
	}

	@Override
	public List<DetallePedido> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
