package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.SegmentoCliente;

public interface ISegmentoClienteUseCase {

	SegmentoCliente crear(SegmentoCliente segmentoCliente);

	SegmentoCliente obtenerPorId(int id);

	List<SegmentoCliente> listar();

	void eliminar(int id);
}
