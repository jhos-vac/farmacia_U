package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.IRutaUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.Ruta;
import com.uisrael.farmacia.dominio.repositorios.IRutaRepositorio;

public class RutaUseCaseImpl implements IRutaUseCase {

	private final IRutaRepositorio repositorio;

	public RutaUseCaseImpl(IRutaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Ruta crear(Ruta ruta) {
		return repositorio.guardar(ruta);
	}

	@Override
	public Ruta obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("Ruta", id));
	}

	@Override
	public List<Ruta> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
