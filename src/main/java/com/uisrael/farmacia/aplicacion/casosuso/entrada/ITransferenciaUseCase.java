package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.Transferencia;

public interface ITransferenciaUseCase {

	Transferencia crear(Transferencia transferencia);

	Transferencia obtenerPorId(int id);

	List<Transferencia> listar();

	void eliminar(int id);
}
