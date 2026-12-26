package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.DetalleCompra;

public interface IDetalleCompraUseCase {

	DetalleCompra crear(DetalleCompra detalleCompra);

	DetalleCompra obtenerPorId(int id);

	List<DetalleCompra> listar();

	void eliminar(int id);
}
