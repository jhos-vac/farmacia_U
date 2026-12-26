package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.Cliente;

public interface IClienteUseCase {

	Cliente crear(Cliente cliente);

	Cliente obtenerPorId(int id);

	List<Cliente> listar();

	void eliminar(int id);
}
