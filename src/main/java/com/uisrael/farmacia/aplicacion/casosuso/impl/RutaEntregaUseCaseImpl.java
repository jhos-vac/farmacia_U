package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.IRutaEntregaUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.RutaEntrega;
import com.uisrael.farmacia.dominio.repositorios.IRutaEntregaRepositorio;

public class RutaEntregaUseCaseImpl implements IRutaEntregaUseCase {

	private final IRutaEntregaRepositorio repositorio;

	public RutaEntregaUseCaseImpl(IRutaEntregaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public RutaEntrega crear(RutaEntrega rutaEntrega) {
		return repositorio.guardar(rutaEntrega);
	}

	@Override
	public RutaEntrega obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("RutaEntrega", id));
	}

	@Override
	public List<RutaEntrega> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
