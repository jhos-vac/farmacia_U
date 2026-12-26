package com.uisrael.farmacia.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Lote;

public interface ILoteRepositorio {

	Lote guardar(Lote lote);

	Optional<Lote> buscarPorId(int id);

	List<Lote> listarTodos();

	void eliminar(int id);
}
