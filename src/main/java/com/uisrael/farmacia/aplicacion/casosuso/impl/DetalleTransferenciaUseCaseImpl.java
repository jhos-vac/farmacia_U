package com.uisrael.farmacia.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmacia.aplicacion.casosuso.entrada.IDetalleTransferenciaUseCase;
import com.uisrael.farmacia.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmacia.dominio.entidades.DetalleTransferencia;
import com.uisrael.farmacia.dominio.repositorios.IDetalleTransferenciaRepositorio;

public class DetalleTransferenciaUseCaseImpl implements IDetalleTransferenciaUseCase {

	private final IDetalleTransferenciaRepositorio repositorio;

	public DetalleTransferenciaUseCaseImpl(IDetalleTransferenciaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public DetalleTransferencia crear(DetalleTransferencia detalleTransferencia) {
		return repositorio.guardar(detalleTransferencia);
	}

	@Override
	public DetalleTransferencia obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("DetalleTransferencia", id));
	}

	@Override
	public List<DetalleTransferencia> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		obtenerPorId(id);
		repositorio.eliminar(id);
	}
}
