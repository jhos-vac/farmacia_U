package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.DetalleTransferencia;

public interface IDetalleTransferenciaUseCase {

	DetalleTransferencia crear(DetalleTransferencia detalleTransferencia);

	DetalleTransferencia obtenerPorId(int id);

	List<DetalleTransferencia> listar();

	void eliminar(int id);
}
