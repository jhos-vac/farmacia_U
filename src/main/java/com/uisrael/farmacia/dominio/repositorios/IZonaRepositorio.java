package com.uisrael.farmacia.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Zona;

public interface IZonaRepositorio {

	Zona guardar(Zona zona);

	Optional<Zona> buscarPorId(int id);

	List<Zona> listarTodos();

	void eliminar(int id);
}
