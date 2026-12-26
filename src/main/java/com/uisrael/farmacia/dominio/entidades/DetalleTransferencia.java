package com.uisrael.farmacia.dominio.entidades;

public class DetalleTransferencia {

	private final Integer idDetalleTransferencia;
	private final Transferencia transferencia;
	private final Lote lote;
	private final Integer cantidad;

	public DetalleTransferencia(Integer idDetalleTransferencia, Transferencia transferencia, Lote lote, Integer cantidad) {

		validarParametros(transferencia, lote, cantidad);

		this.idDetalleTransferencia = idDetalleTransferencia;
		this.transferencia = transferencia;
		this.lote = lote;
		this.cantidad = cantidad;
	}

	private void validarParametros(Transferencia transferencia, Lote lote, Integer cantidad) {
		if (transferencia == null) {
			throw new IllegalArgumentException("El campo transferencia es obligatorio");
		}
		if (lote == null) {
			throw new IllegalArgumentException("El campo lote es obligatorio");
		}
		if (cantidad == null) {
			throw new IllegalArgumentException("El campo cantidad es obligatorio");
		}
	}

	public Integer getIdDetalleTransferencia() {
		return idDetalleTransferencia;
	}

	public Transferencia getTransferencia() {
		return transferencia;
	}

	public Lote getLote() {
		return lote;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	@Override
	public String toString() {
		return "DetalleTransferencia [idDetalleTransferencia=" + idDetalleTransferencia + ", cantidad=" + cantidad + "]";
	}
}
