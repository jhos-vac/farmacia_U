package com.uisrael.farmacia.dominio.entidades;

import java.math.BigDecimal;

public class DetallePedido {

	private final Integer idDetalle;
	private final Pedido pedido;
	private final Lote lote;
	private final Integer cantidad;
	private final BigDecimal precioUnitario;
	private final BigDecimal subtotal;

	public DetallePedido(Integer idDetalle, Pedido pedido, Lote lote, Integer cantidad, BigDecimal precioUnitario, BigDecimal subtotal) {

		validarParametros(pedido, lote, cantidad, precioUnitario);

		this.idDetalle = idDetalle;
		this.pedido = pedido;
		this.lote = lote;
		this.cantidad = cantidad;
		this.precioUnitario = precioUnitario;
		this.subtotal = subtotal;
	}

	private void validarParametros(Pedido pedido, Lote lote, Integer cantidad, BigDecimal precioUnitario) {
		if (pedido == null) {
			throw new IllegalArgumentException("El campo pedido es obligatorio");
		}
		if (lote == null) {
			throw new IllegalArgumentException("El campo lote es obligatorio");
		}
		if (cantidad == null) {
			throw new IllegalArgumentException("El campo cantidad es obligatorio");
		}
		if (precioUnitario == null) {
			throw new IllegalArgumentException("El campo precio unitario es obligatorio");
		}
	}

	public Integer getIdDetalle() {
		return idDetalle;
	}

	public Pedido getPedido() {
		return pedido;
	}

	public Lote getLote() {
		return lote;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	public BigDecimal getPrecioUnitario() {
		return precioUnitario;
	}

	public BigDecimal getSubtotal() {
		return subtotal;
	}

	@Override
	public String toString() {
		return "DetallePedido [idDetalle=" + idDetalle + ", cantidad=" + cantidad + ", precioUnitario=" + precioUnitario + ", subtotal=" + subtotal + "]";
	}
}
