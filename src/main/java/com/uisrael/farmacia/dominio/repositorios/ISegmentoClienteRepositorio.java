package com.uisrael.farmacia.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.SegmentoCliente;

public interface ISegmentoClienteRepositorio {

	SegmentoCliente guardar(SegmentoCliente segmentoCliente);

	Optional<SegmentoCliente> buscarPorId(int id);

	List<SegmentoCliente> listarTodos();

	void eliminar(int id);
}
