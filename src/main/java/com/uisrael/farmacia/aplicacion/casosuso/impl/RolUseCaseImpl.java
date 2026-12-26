package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.IRolUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.Rol;
import com.uisrael.farmacia.dominio.repositorios.IRolRepositorio;

public class RolUseCaseImpl implements IRolUseCase {

	private final IRolRepositorio repositorio;

	public RolUseCaseImpl(IRolRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Rol crear(Rol rol) {
		return repositorio.guardar(rol);
	}

	@Override
	public Rol obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("Rol", id));
	}

	@Override
	public List<Rol> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
