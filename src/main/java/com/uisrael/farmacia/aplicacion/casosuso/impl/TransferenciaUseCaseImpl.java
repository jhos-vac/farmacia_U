package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.ITransferenciaUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.Transferencia;
import com.uisrael.farmacia.dominio.repositorios.ITransferenciaRepositorio;

public class TransferenciaUseCaseImpl implements ITransferenciaUseCase {

	private final ITransferenciaRepositorio repositorio;

	public TransferenciaUseCaseImpl(ITransferenciaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Transferencia crear(Transferencia transferencia) {
		return repositorio.guardar(transferencia);
	}

	@Override
	public Transferencia obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("Transferencia", id));
	}

	@Override
	public List<Transferencia> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
