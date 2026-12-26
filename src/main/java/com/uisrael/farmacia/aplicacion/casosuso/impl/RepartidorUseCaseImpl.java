package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.IRepartidorUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.Repartidor;
import com.uisrael.farmacia.dominio.repositorios.IRepartidorRepositorio;

public class RepartidorUseCaseImpl implements IRepartidorUseCase {

	private final IRepartidorRepositorio repositorio;

	public RepartidorUseCaseImpl(IRepartidorRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Repartidor crear(Repartidor repartidor) {
		return repositorio.guardar(repartidor);
	}

	@Override
	public Repartidor obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("Repartidor", id));
	}

	@Override
	public List<Repartidor> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
