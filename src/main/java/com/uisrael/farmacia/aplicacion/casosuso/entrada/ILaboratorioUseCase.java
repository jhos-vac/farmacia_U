package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.Laboratorio;

public interface ILaboratorioUseCase {

	Laboratorio crear(Laboratorio laboratorio);

	Laboratorio obtenerPorId(int id);

	List<Laboratorio> listar();

	void eliminar(int id);
}
