package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.ILoteUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.Lote;
import com.uisrael.farmacia.dominio.repositorios.ILoteRepositorio;

public class LoteUseCaseImpl implements ILoteUseCase {

	private final ILoteRepositorio repositorio;

	public LoteUseCaseImpl(ILoteRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Lote crear(Lote lote) {
		return repositorio.guardar(lote);
	}

	@Override
	public Lote obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("Lote", id));
	}

	@Override
	public List<Lote> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
