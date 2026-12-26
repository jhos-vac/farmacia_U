package com.uisrael.farmacia.dominio.entidades;

import java.math.BigDecimal;

public class Farmacia {

	private final Integer idFarmacia;
	private final String codigo;
	private final String nombre;
	private final String direccion;
	private final String telefono;
	private final Zona zona;
	private final BigDecimal latitud;
	private final BigDecimal longitud;
	private final Usuario responsable;
	private final Boolean activo;

	public Farmacia(Integer idFarmacia, String codigo, String nombre, String direccion, String telefono, Zona zona, BigDecimal latitud, BigDecimal longitud, Usuario responsable, Boolean activo) {

		validarParametros(codigo, nombre, direccion, zona);

		this.idFarmacia = idFarmacia;
		this.codigo = codigo;
		this.nombre = nombre;
		this.direccion = direccion;
		this.telefono = telefono;
		this.zona = zona;
		this.latitud = latitud;
		this.longitud = longitud;
		this.responsable = responsable;
		this.activo = activo != null ? activo : true;
	}

	private void validarParametros(String codigo, String nombre, String direccion, Zona zona) {
		if (codigo == null || codigo.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo codigo es obligatorio");
		}
		if (nombre == null || nombre.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo nombre es obligatorio");
		}
		if (direccion == null || direccion.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo direccion es obligatorio");
		}
		if (zona == null) {
			throw new IllegalArgumentException("El campo zona es obligatorio");
		}
	}

	public Integer getIdFarmacia() {
		return idFarmacia;
	}

	public String getCodigo() {
		return codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public String getDireccion() {
		return direccion;
	}

	public String getTelefono() {
		return telefono;
	}

	public Zona getZona() {
		return zona;
	}

	public BigDecimal getLatitud() {
		return latitud;
	}

	public BigDecimal getLongitud() {
		return longitud;
	}

	public Usuario getResponsable() {
		return responsable;
	}

	public Boolean getActivo() {
		return activo;
	}

	@Override
	public String toString() {
		return "Farmacia [idFarmacia=" + idFarmacia + ", codigo=" + codigo + ", nombre=" + nombre + ", direccion=" + direccion + ", telefono=" + telefono + ", latitud=" + latitud + ", longitud=" + longitud + ", activo=" + activo + "]";
	}
}
