package com.uisrael.farmacia.dominio.entidades;

import java.util.HashSet;
import java.util.Set;

public class Rol {

	private final Integer idRol;
	private final String nombre;
	private final String descripcion;
	private final Set<Permiso> permisos;

	public Rol(Integer idRol, String nombre, String descripcion, Set<Permiso> permisos) {

		validarParametros(nombre);

		this.idRol = idRol;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.permisos = permisos != null ? permisos : new HashSet<>();
	}

	private void validarParametros(String nombre) {
		if (nombre == null || nombre.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo nombre es obligatorio");
		}
	}

	public Integer getIdRol() {
		return idRol;
	}

	public String getNombre() {
		return nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public Set<Permiso> getPermisos() {
		return permisos;
	}

	@Override
	public String toString() {
		return "Rol [idRol=" + idRol + ", nombre=" + nombre + ", descripcion=" + descripcion + "]";
	}
}
