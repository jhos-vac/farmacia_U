package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.IVehiculoUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.Vehiculo;
import com.uisrael.farmacia.dominio.repositorios.IVehiculoRepositorio;

public class VehiculoUseCaseImpl implements IVehiculoUseCase {

	private final IVehiculoRepositorio repositorio;

	public VehiculoUseCaseImpl(IVehiculoRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Vehiculo crear(Vehiculo vehiculo) {
		return repositorio.guardar(vehiculo);
	}

	@Override
	public Vehiculo obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("Vehiculo", id));
	}

	@Override
	public List<Vehiculo> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
