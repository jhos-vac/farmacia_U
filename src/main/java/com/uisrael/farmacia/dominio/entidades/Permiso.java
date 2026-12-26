package com.uisrael.farmacia.dominio.entidades;

public class Permiso {

	private final Integer idPermiso;
	private final String codigo;
	private final String descripcion;

	public Permiso(Integer idPermiso, String codigo, String descripcion) {

		validarParametros(codigo, descripcion);

		this.idPermiso = idPermiso;
		this.codigo = codigo;
		this.descripcion = descripcion;
	}

	private void validarParametros(String codigo, String descripcion) {
		if (codigo == null || codigo.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo codigo es obligatorio");
		}
		if (descripcion == null || descripcion.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo descripcion es obligatorio");
		}
	}

	public Integer getIdPermiso() {
		return idPermiso;
	}

	public String getCodigo() {
		return codigo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	@Override
	public String toString() {
		return "Permiso [idPermiso=" + idPermiso + ", codigo=" + codigo + ", descripcion=" + descripcion + "]";
	}
}
