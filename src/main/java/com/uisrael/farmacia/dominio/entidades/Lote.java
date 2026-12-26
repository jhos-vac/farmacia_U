package com.uisrael.farmacia.dominio.entidades;

import java.time.LocalDate;

public class Lote {

	private final Integer idLote;
	private final Producto producto;
	private final String numeroLote;
	private final LocalDate fechaFabricacion;
	private final LocalDate fechaVencimiento;

	public Lote(Integer idLote, Producto producto, String numeroLote, LocalDate fechaFabricacion, LocalDate fechaVencimiento) {

		validarParametros(producto, numeroLote, fechaFabricacion, fechaVencimiento);
		if (!fechaVencimiento.isAfter(fechaFabricacion)) {
			throw new IllegalArgumentException("La fecha de vencimiento debe ser posterior a la de fabricación");
		}

		this.idLote = idLote;
		this.producto = producto;
		this.numeroLote = numeroLote;
		this.fechaFabricacion = fechaFabricacion;
		this.fechaVencimiento = fechaVencimiento;
	}

	private void validarParametros(Producto producto, String numeroLote, LocalDate fechaFabricacion, LocalDate fechaVencimiento) {
		if (producto == null) {
			throw new IllegalArgumentException("El campo producto es obligatorio");
		}
		if (numeroLote == null || numeroLote.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo numero lote es obligatorio");
		}
		if (fechaFabricacion == null) {
			throw new IllegalArgumentException("El campo fecha fabricacion es obligatorio");
		}
		if (fechaVencimiento == null) {
			throw new IllegalArgumentException("El campo fecha vencimiento es obligatorio");
		}
	}

	public Integer getIdLote() {
		return idLote;
	}

	public Producto getProducto() {
		return producto;
	}

	public String getNumeroLote() {
		return numeroLote;
	}

	public LocalDate getFechaFabricacion() {
		return fechaFabricacion;
	}

	public LocalDate getFechaVencimiento() {
		return fechaVencimiento;
	}

	@Override
	public String toString() {
		return "Lote [idLote=" + idLote + ", numeroLote=" + numeroLote + ", fechaFabricacion=" + fechaFabricacion + ", fechaVencimiento=" + fechaVencimiento + "]";
	}
}
