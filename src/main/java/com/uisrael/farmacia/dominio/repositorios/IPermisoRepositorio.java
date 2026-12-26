package com.uisrael.farmacia.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Permiso;

public interface IPermisoRepositorio {

	Permiso guardar(Permiso permiso);

	Optional<Permiso> buscarPorId(int id);

	List<Permiso> listarTodos();

	void eliminar(int id);
}
