package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.DetallePedido;

public interface IDetallePedidoUseCase {

	DetallePedido crear(DetallePedido detallePedido);

	DetallePedido obtenerPorId(int id);

	List<DetallePedido> listar();

	void eliminar(int id);
}
