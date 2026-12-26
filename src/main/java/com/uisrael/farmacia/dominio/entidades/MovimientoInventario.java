package com.uisrael.farmacia.dominio.entidades;

import java.time.LocalDateTime;

public class MovimientoInventario {

	private final Integer idMovimiento;
	private final Farmacia farmacia;
	private final Lote lote;
	private final String tipo;
	private final Integer cantidad;
	private final Usuario usuario;
	private final Pedido pedido;
	private final Compra compra;
	private final Transferencia transferencia;
	private final String observacion;
	private final LocalDateTime fecha;

	public MovimientoInventario(Integer idMovimiento, Farmacia farmacia, Lote lote, String tipo, Integer cantidad, Usuario usuario, Pedido pedido, Compra compra, Transferencia transferencia, String observacion, LocalDateTime fecha) {

		validarParametros(farmacia, lote, tipo, cantidad, usuario);

		this.idMovimiento = idMovimiento;
		this.farmacia = farmacia;
		this.lote = lote;
		this.tipo = tipo;
		this.cantidad = cantidad;
		this.usuario = usuario;
		this.pedido = pedido;
		this.compra = compra;
		this.transferencia = transferencia;
		this.observacion = observacion;
		this.fecha = fecha;
	}

	private void validarParametros(Farmacia farmacia, Lote lote, String tipo, Integer cantidad, Usuario usuario) {
		if (farmacia == null) {
			throw new IllegalArgumentException("El campo farmacia es obligatorio");
		}
		if (lote == null) {
			throw new IllegalArgumentException("El campo lote es obligatorio");
		}
		if (tipo == null || tipo.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo tipo es obligatorio");
		}
		if (cantidad == null) {
			throw new IllegalArgumentException("El campo cantidad es obligatorio");
		}
		if (usuario == null) {
			throw new IllegalArgumentException("El campo usuario es obligatorio");
		}
	}

	public Integer getIdMovimiento() {
		return idMovimiento;
	}

	public Farmacia getFarmacia() {
		return farmacia;
	}

	public Lote getLote() {
		return lote;
	}

	public String getTipo() {
		return tipo;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public Pedido getPedido() {
		return pedido;
	}

	public Compra getCompra() {
		return compra;
	}

	public Transferencia getTransferencia() {
		return transferencia;
	}

	public String getObservacion() {
		return observacion;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	@Override
	public String toString() {
		return "MovimientoInventario [idMovimiento=" + idMovimiento + ", tipo=" + tipo + ", cantidad=" + cantidad + ", observacion=" + observacion + ", fecha=" + fecha + "]";
	}
}
