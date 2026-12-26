package com.uisrael.farmacia.dominio.entidades;

import java.math.BigDecimal;

public class SegmentoCliente {

	private final Integer idSegmento;
	private final String nombre;
	private final Integer comprasMinimas;
	private final BigDecimal montoMinimo;
	private final BigDecimal descuentoPct;
	private final String descripcion;

	public SegmentoCliente(Integer idSegmento, String nombre, Integer comprasMinimas, BigDecimal montoMinimo, BigDecimal descuentoPct, String descripcion) {

		validarParametros(nombre, comprasMinimas, montoMinimo);

		this.idSegmento = idSegmento;
		this.nombre = nombre;
		this.comprasMinimas = comprasMinimas;
		this.montoMinimo = montoMinimo;
		this.descuentoPct = descuentoPct != null ? descuentoPct : BigDecimal.ZERO;
		this.descripcion = descripcion;
	}

	private void validarParametros(String nombre, Integer comprasMinimas, BigDecimal montoMinimo) {
		if (nombre == null || nombre.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo nombre es obligatorio");
		}
		if (comprasMinimas == null) {
			throw new IllegalArgumentException("El campo compras minimas es obligatorio");
		}
		if (montoMinimo == null) {
			throw new IllegalArgumentException("El campo monto minimo es obligatorio");
		}
	}

	public Integer getIdSegmento() {
		return idSegmento;
	}

	public String getNombre() {
		return nombre;
	}

	public Integer getComprasMinimas() {
		return comprasMinimas;
	}

	public BigDecimal getMontoMinimo() {
		return montoMinimo;
	}

	public BigDecimal getDescuentoPct() {
		return descuentoPct;
	}

	public String getDescripcion() {
		return descripcion;
	}

	@Override
	public String toString() {
		return "SegmentoCliente [idSegmento=" + idSegmento + ", nombre=" + nombre + ", comprasMinimas=" + comprasMinimas + ", montoMinimo=" + montoMinimo + ", descuentoPct=" + descuentoPct + ", descripcion=" + descripcion + "]";
	}
}
