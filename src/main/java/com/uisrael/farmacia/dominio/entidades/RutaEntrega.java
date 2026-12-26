package com.uisrael.farmacia.dominio.entidades;

import java.time.LocalDateTime;

public class RutaEntrega {

	private final Integer idEntrega;
	private final Ruta ruta;
	private final Pedido pedido;
	private final Transferencia transferencia;
	private final Short ordenEntrega;
	private final LocalDateTime fechaEntrega;

	public RutaEntrega(Integer idEntrega, Ruta ruta, Pedido pedido, Transferencia transferencia, Short ordenEntrega, LocalDateTime fechaEntrega) {

		validarParametros(ruta, ordenEntrega);

		this.idEntrega = idEntrega;
		this.ruta = ruta;
		this.pedido = pedido;
		this.transferencia = transferencia;
		this.ordenEntrega = ordenEntrega;
		this.fechaEntrega = fechaEntrega;
	}

	private void validarParametros(Ruta ruta, Short ordenEntrega) {
		if (ruta == null) {
			throw new IllegalArgumentException("El campo ruta es obligatorio");
		}
		if (ordenEntrega == null) {
			throw new IllegalArgumentException("El campo orden entrega es obligatorio");
		}
	}

	public Integer getIdEntrega() {
		return idEntrega;
	}

	public Ruta getRuta() {
		return ruta;
	}

	public Pedido getPedido() {
		return pedido;
	}

	public Transferencia getTransferencia() {
		return transferencia;
	}

	public Short getOrdenEntrega() {
		return ordenEntrega;
	}

	public LocalDateTime getFechaEntrega() {
		return fechaEntrega;
	}

	@Override
	public String toString() {
		return "RutaEntrega [idEntrega=" + idEntrega + ", ordenEntrega=" + ordenEntrega + ", fechaEntrega=" + fechaEntrega + "]";
	}
}
