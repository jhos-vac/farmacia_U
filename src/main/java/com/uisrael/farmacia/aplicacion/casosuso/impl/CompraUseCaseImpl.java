package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.ICompraUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.Compra;
import com.uisrael.farmacia.dominio.repositorios.ICompraRepositorio;

public class CompraUseCaseImpl implements ICompraUseCase {

	private final ICompraRepositorio repositorio;

	public CompraUseCaseImpl(ICompraRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Compra crear(Compra compra) {
		return repositorio.guardar(compra);
	}

	@Override
	public Compra obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("Compra", id));
	}

	@Override
	public List<Compra> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
