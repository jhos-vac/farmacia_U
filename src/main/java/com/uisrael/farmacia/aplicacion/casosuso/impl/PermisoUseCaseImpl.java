package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.IPermisoUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.Permiso;
import com.uisrael.farmacia.dominio.repositorios.IPermisoRepositorio;

public class PermisoUseCaseImpl implements IPermisoUseCase {

	private final IPermisoRepositorio repositorio;

	public PermisoUseCaseImpl(IPermisoRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Permiso crear(Permiso permiso) {
		return repositorio.guardar(permiso);
	}

	@Override
	public Permiso obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("Permiso", id));
	}

	@Override
	public List<Permiso> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
