package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.IInventarioUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.Inventario;
import com.uisrael.farmacia.dominio.repositorios.IInventarioRepositorio;

public class InventarioUseCaseImpl implements IInventarioUseCase {

	private final IInventarioRepositorio repositorio;

	public InventarioUseCaseImpl(IInventarioRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Inventario crear(Inventario inventario) {
		return repositorio.guardar(inventario);
	}

	@Override
	public Inventario obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("Inventario", id));
	}

	@Override
	public List<Inventario> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
