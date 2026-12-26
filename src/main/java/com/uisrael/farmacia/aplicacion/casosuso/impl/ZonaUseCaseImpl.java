package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.IZonaUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.Zona;
import com.uisrael.farmacia.dominio.repositorios.IZonaRepositorio;

public class ZonaUseCaseImpl implements IZonaUseCase {

	private final IZonaRepositorio repositorio;

	public ZonaUseCaseImpl(IZonaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Zona crear(Zona zona) {
		return repositorio.guardar(zona);
	}

	@Override
	public Zona obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("Zona", id));
	}

	@Override
	public List<Zona> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
