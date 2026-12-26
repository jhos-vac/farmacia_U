package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.IFarmaciaUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.Farmacia;
import com.uisrael.farmacia.dominio.repositorios.IFarmaciaRepositorio;

public class FarmaciaUseCaseImpl implements IFarmaciaUseCase {

	private final IFarmaciaRepositorio repositorio;

	public FarmaciaUseCaseImpl(IFarmaciaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Farmacia crear(Farmacia farmacia) {
		return repositorio.guardar(farmacia);
	}

	@Override
	public Farmacia obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("Farmacia", id));
	}

	@Override
	public List<Farmacia> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
