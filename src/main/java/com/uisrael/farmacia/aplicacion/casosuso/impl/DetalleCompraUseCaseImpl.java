package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.IDetalleCompraUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.DetalleCompra;
import com.uisrael.farmacia.dominio.repositorios.IDetalleCompraRepositorio;

public class DetalleCompraUseCaseImpl implements IDetalleCompraUseCase {

	private final IDetalleCompraRepositorio repositorio;

	public DetalleCompraUseCaseImpl(IDetalleCompraRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public DetalleCompra crear(DetalleCompra detalleCompra) {
		return repositorio.guardar(detalleCompra);
	}

	@Override
	public DetalleCompra obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("DetalleCompra", id));
	}

	@Override
	public List<DetalleCompra> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
