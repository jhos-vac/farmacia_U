package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.IMovimientoInventarioUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.MovimientoInventario;
import com.uisrael.farmacia.dominio.repositorios.IMovimientoInventarioRepositorio;

public class MovimientoInventarioUseCaseImpl implements IMovimientoInventarioUseCase {

	private final IMovimientoInventarioRepositorio repositorio;

	public MovimientoInventarioUseCaseImpl(IMovimientoInventarioRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public MovimientoInventario crear(MovimientoInventario movimientoInventario) {
		return repositorio.guardar(movimientoInventario);
	}

	@Override
	public MovimientoInventario obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("MovimientoInventario", id));
	}

	@Override
	public List<MovimientoInventario> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
