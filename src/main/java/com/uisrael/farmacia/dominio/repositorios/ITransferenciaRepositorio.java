package com.uisrael.farmacia.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Transferencia;

public interface ITransferenciaRepositorio {

	Transferencia guardar(Transferencia transferencia);

	Optional<Transferencia> buscarPorId(int id);

	List<Transferencia> listarTodos();

	void eliminar(int id);
}
