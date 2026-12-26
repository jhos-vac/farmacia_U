package com.uisrael.farmacia.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmacia.dominio.entidades.Usuario;

public interface IUsuarioUseCase {

	Usuario crear(Usuario usuario);

	Usuario obtenerPorId(int id);

	List<Usuario> listar();

	void eliminar(int id);
}
