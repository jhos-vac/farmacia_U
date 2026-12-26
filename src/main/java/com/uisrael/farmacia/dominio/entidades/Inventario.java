package com.uisrael.farmacia.dominio.entidades;

import java.time.LocalDateTime;

public class Inventario {

	private final Integer idInventario;
	private final Farmacia farmacia;
	private final Lote lote;
	private final Integer cantidad;
	private final LocalDateTime fechaActualizacion;

	public Inventario(Integer idInventario, Farmacia farmacia, Lote lote, Integer cantidad, LocalDateTime fechaActualizacion) {

		validarParametros(farmacia, lote);

		this.idInventario = idInventario;
		this.farmacia = farmacia;
		this.lote = lote;
		this.cantidad = cantidad != null ? cantidad : 0;
		this.fechaActualizacion = fechaActualizacion;
	}

	private void validarParametros(Farmacia farmacia, Lote lote) {
		if (farmacia == null) {
			throw new IllegalArgumentException("El campo farmacia es obligatorio");
		}
		if (lote == null) {
			throw new IllegalArgumentException("El campo lote es obligatorio");
		}
	}

	public Integer getIdInventario() {
		return idInventario;
	}

	public Farmacia getFarmacia() {
		return farmacia;
	}

	public Lote getLote() {
		return lote;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	public LocalDateTime getFechaActualizacion() {
		return fechaActualizacion;
	}

	@Override
	public String toString() {
		return "Inventario [idInventario=" + idInventario + ", cantidad=" + cantidad + ", fechaActualizacion=" + fechaActualizacion + "]";
	}
}
