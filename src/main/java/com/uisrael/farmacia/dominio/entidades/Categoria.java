package com.uisrael.farmacia.dominio.entidades;

public class Categoria {

	private final Integer idCategoria;
	private final String nombre;
	private final String descripcion;
	private final Boolean activo;

	public Categoria(Integer idCategoria, String nombre, String descripcion, Boolean activo) {

		validarParametros(nombre);

		this.idCategoria = idCategoria;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.activo = activo != null ? activo : true;
	}

	private void validarParametros(String nombre) {
		if (nombre == null || nombre.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo nombre es obligatorio");
		}
	}

	public Integer getIdCategoria() {
		return idCategoria;
	}

	public String getNombre() {
		return nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public Boolean getActivo() {
		return activo;
	}

	@Override
	public String toString() {
		return "Categoria [idCategoria=" + idCategoria + ", nombre=" + nombre + ", descripcion=" + descripcion + ", activo=" + activo + "]";
	}
}
