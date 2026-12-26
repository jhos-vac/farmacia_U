package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.IPedidoUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.Pedido;
import com.uisrael.farmacia.dominio.repositorios.IPedidoRepositorio;

public class PedidoUseCaseImpl implements IPedidoUseCase {

	private final IPedidoRepositorio repositorio;

	public PedidoUseCaseImpl(IPedidoRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Pedido crear(Pedido pedido) {
		return repositorio.guardar(pedido);
	}

	@Override
	public Pedido obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("Pedido", id));
	}

	@Override
	public List<Pedido> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
