package com.uisrael.farmacia.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Cliente {

	private final Integer idCliente;
	private final String tipo;
	private final String identificacion;
	private final String nombre;
	private final String correo;
	private final String telefono;
	private final String direccion;
	private final Zona zona;
	private final BigDecimal latitud;
	private final BigDecimal longitud;
	private final SegmentoCliente segmento;
	private final LocalDateTime fechaRegistro;
	private final Boolean activo;

	public Cliente(Integer idCliente, String tipo, String identificacion, String nombre, String correo, String telefono, String direccion, Zona zona, BigDecimal latitud, BigDecimal longitud, SegmentoCliente segmento, LocalDateTime fechaRegistro, Boolean activo) {

		validarParametros(tipo, identificacion, nombre, direccion, zona, segmento);

		this.idCliente = idCliente;
		this.tipo = tipo;
		this.identificacion = identificacion;
		this.nombre = nombre;
		this.correo = correo;
		this.telefono = telefono;
		this.direccion = direccion;
		this.zona = zona;
		this.latitud = latitud;
		this.longitud = longitud;
		this.segmento = segmento;
		this.fechaRegistro = fechaRegistro;
		this.activo = activo != null ? activo : true;
	}

	private void validarParametros(String tipo, String identificacion, String nombre, String direccion, Zona zona, SegmentoCliente segmento) {
		if (tipo == null || tipo.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo tipo es obligatorio");
		}
		if (identificacion == null || identificacion.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo identificacion es obligatorio");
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
		if (segmento == null) {
			throw new IllegalArgumentException("El campo segmento es obligatorio");
		}
	}

	public Integer getIdCliente() {
		return idCliente;
	}

	public String getTipo() {
		return tipo;
	}

	public String getIdentificacion() {
		return identificacion;
	}

	public String getNombre() {
		return nombre;
	}

	public String getCorreo() {
		return correo;
	}

	public String getTelefono() {
		return telefono;
	}

	public String getDireccion() {
		return direccion;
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

	public SegmentoCliente getSegmento() {
		return segmento;
	}

	public LocalDateTime getFechaRegistro() {
		return fechaRegistro;
	}

	public Boolean getActivo() {
		return activo;
	}

	@Override
	public String toString() {
		return "Cliente [idCliente=" + idCliente + ", tipo=" + tipo + ", identificacion=" + identificacion + ", nombre=" + nombre + ", correo=" + correo + ", telefono=" + telefono + ", direccion=" + direccion + ", latitud=" + latitud + ", longitud=" + longitud + ", fechaRegistro=" + fechaRegistro + ", activo=" + activo + "]";
	}
}
