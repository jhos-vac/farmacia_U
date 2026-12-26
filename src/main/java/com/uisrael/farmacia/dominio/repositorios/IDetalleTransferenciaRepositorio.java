package com.uisrael.farmacia.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.DetalleTransferencia;

public interface IDetalleTransferenciaRepositorio {

	DetalleTransferencia guardar(DetalleTransferencia detalleTransferencia);

	Optional<DetalleTransferencia> buscarPorId(int id);

	List<DetalleTransferencia> listarTodos();

	void eliminar(int id);
}
