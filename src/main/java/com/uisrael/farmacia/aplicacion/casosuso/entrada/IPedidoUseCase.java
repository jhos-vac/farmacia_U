package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.Pedido;

public interface IPedidoUseCase {

	Pedido crear(Pedido pedido);

	Pedido obtenerPorId(int id);

	List<Pedido> listar();

	void eliminar(int id);
}
