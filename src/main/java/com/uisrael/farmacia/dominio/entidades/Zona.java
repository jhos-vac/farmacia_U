package com.uisrael.farmacia.dominio.entidades;

public class Zona {

	private final Integer idZona;
	private final String nombre;
	private final String ciudad;

	public Zona(Integer idZona, String nombre, String ciudad) {

		validarParametros(nombre, ciudad);

		this.idZona = idZona;
		this.nombre = nombre;
		this.ciudad = ciudad;
	}

	private void validarParametros(String nombre, String ciudad) {
		if (nombre == null || nombre.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo nombre es obligatorio");
		}
		if (ciudad == null || ciudad.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo ciudad es obligatorio");
		}
	}

	public Integer getIdZona() {
		return idZona;
	}

	public String getNombre() {
		return nombre;
	}

	public String getCiudad() {
		return ciudad;
	}

	@Override
	public String toString() {
		return "Zona [idZona=" + idZona + ", nombre=" + nombre + ", ciudad=" + ciudad + "]";
	}
}
