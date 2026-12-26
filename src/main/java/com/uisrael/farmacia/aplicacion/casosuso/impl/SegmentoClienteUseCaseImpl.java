package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.ISegmentoClienteUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.SegmentoCliente;
import com.uisrael.farmacia.dominio.repositorios.ISegmentoClienteRepositorio;

public class SegmentoClienteUseCaseImpl implements ISegmentoClienteUseCase {

	private final ISegmentoClienteRepositorio repositorio;

	public SegmentoClienteUseCaseImpl(ISegmentoClienteRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public SegmentoCliente crear(SegmentoCliente segmentoCliente) {
		return repositorio.guardar(segmentoCliente);
	}

	@Override
	public SegmentoCliente obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("SegmentoCliente", id));
	}

	@Override
	public List<SegmentoCliente> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
