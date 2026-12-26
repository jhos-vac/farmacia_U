package com.uisrael.farmacia.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Compra;

public interface ICompraRepositorio {

	Compra guardar(Compra compra);

	Optional<Compra> buscarPorId(int id);

	List<Compra> listarTodos();

	void eliminar(int id);
}
