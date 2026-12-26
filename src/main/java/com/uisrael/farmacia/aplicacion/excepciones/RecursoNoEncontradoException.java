package com.uisrael.farmacia.aplicacion.excepciones;

public class RecursoNoEncontradoException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public RecursoNoEncontradoException(String recurso, int id) {
		super("No se encontró " + recurso + " con id " + id);
	}
}
