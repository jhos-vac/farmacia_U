package com.uisrael.farmacia.dominio.entidades;

import java.math.BigDecimal;

public class DetalleCompra {

	private final Integer idDetalleCompra;
	private final Compra compra;
	private final Lote lote;
	private final Integer cantidad;
	private final BigDecimal costoUnitario;

	public DetalleCompra(Integer idDetalleCompra, Compra compra, Lote lote, Integer cantidad, BigDecimal costoUnitario) {

		validarParametros(compra, lote, cantidad, costoUnitario);

		this.idDetalleCompra = idDetalleCompra;
		this.compra = compra;
		this.lote = lote;
		this.cantidad = cantidad;
		this.costoUnitario = costoUnitario;
	}

	private void validarParametros(Compra compra, Lote lote, Integer cantidad, BigDecimal costoUnitario) {
		if (compra == null) {
			throw new IllegalArgumentException("El campo compra es obligatorio");
		}
		if (lote == null) {
			throw new IllegalArgumentException("El campo lote es obligatorio");
		}
		if (cantidad == null) {
			throw new IllegalArgumentException("El campo cantidad es obligatorio");
		}
		if (costoUnitario == null) {
			throw new IllegalArgumentException("El campo costo unitario es obligatorio");
		}
	}

	public Integer getIdDetalleCompra() {
		return idDetalleCompra;
	}

	public Compra getCompra() {
		return compra;
	}

	public Lote getLote() {
		return lote;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	public BigDecimal getCostoUnitario() {
		return costoUnitario;
	}

	@Override
	public String toString() {
		return "DetalleCompra [idDetalleCompra=" + idDetalleCompra + ", cantidad=" + cantidad + ", costoUnitario=" + costoUnitario + "]";
	}
}
