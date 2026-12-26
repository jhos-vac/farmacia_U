package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.ILaboratorioUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.Laboratorio;
import com.uisrael.farmacia.dominio.repositorios.ILaboratorioRepositorio;

public class LaboratorioUseCaseImpl implements ILaboratorioUseCase {

	private final ILaboratorioRepositorio repositorio;

	public LaboratorioUseCaseImpl(ILaboratorioRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Laboratorio crear(Laboratorio laboratorio) {
		return repositorio.guardar(laboratorio);
	}

	@Override
	public Laboratorio obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("Laboratorio", id));
	}

	@Override
	public List<Laboratorio> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
