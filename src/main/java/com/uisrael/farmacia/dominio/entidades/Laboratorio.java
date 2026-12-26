package com.uisrael.farmacia.dominio.entidades;

public class Laboratorio {

	private final Integer idLaboratorio;
	private final String ruc;
	private final String nombre;
	private final String telefono;
	private final String correo;
	private final String direccion;
	private final Boolean activo;

	public Laboratorio(Integer idLaboratorio, String ruc, String nombre, String telefono, String correo, String direccion, Boolean activo) {

		validarParametros(ruc, nombre);
		if (!ruc.matches("^[0-9]{13}$")) {
			throw new IllegalArgumentException("El RUC debe tener 13 dígitos");
		}

		this.idLaboratorio = idLaboratorio;
		this.ruc = ruc;
		this.nombre = nombre;
		this.telefono = telefono;
		this.correo = correo;
		this.direccion = direccion;
		this.activo = activo != null ? activo : true;
	}

	private void validarParametros(String ruc, String nombre) {
		if (ruc == null || ruc.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo ruc es obligatorio");
		}
		if (nombre == null || nombre.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo nombre es obligatorio");
		}
	}

	public Integer getIdLaboratorio() {
		return idLaboratorio;
	}

	public String getRuc() {
		return ruc;
	}

	public String getNombre() {
		return nombre;
	}

	public String getTelefono() {
		return telefono;
	}

	public String getCorreo() {
		return correo;
	}

	public String getDireccion() {
		return direccion;
	}

	public Boolean getActivo() {
		return activo;
	}

	@Override
	public String toString() {
		return "Laboratorio [idLaboratorio=" + idLaboratorio + ", ruc=" + ruc + ", nombre=" + nombre + ", telefono=" + telefono + ", correo=" + correo + ", direccion=" + direccion + ", activo=" + activo + "]";
	}
}
