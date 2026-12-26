package com.uisrael.farmacia.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Compra {

	private final Integer idCompra;
	private final String numeroFactura;
	private final Laboratorio laboratorio;
	private final Farmacia farmacia;
	private final Usuario usuario;
	private final String estado;
	private final BigDecimal total;
	private final LocalDateTime fecha;

	public Compra(Integer idCompra, String numeroFactura, Laboratorio laboratorio, Farmacia farmacia, Usuario usuario, String estado, BigDecimal total, LocalDateTime fecha) {

		validarParametros(numeroFactura, laboratorio, farmacia, usuario);

		this.idCompra = idCompra;
		this.numeroFactura = numeroFactura;
		this.laboratorio = laboratorio;
		this.farmacia = farmacia;
		this.usuario = usuario;
		this.estado = estado != null ? estado : "REGISTRADA";
		this.total = total != null ? total : BigDecimal.ZERO;
		this.fecha = fecha;
	}

	private void validarParametros(String numeroFactura, Laboratorio laboratorio, Farmacia farmacia, Usuario usuario) {
		if (numeroFactura == null || numeroFactura.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo numero factura es obligatorio");
		}
		if (laboratorio == null) {
			throw new IllegalArgumentException("El campo laboratorio es obligatorio");
		}
		if (farmacia == null) {
			throw new IllegalArgumentException("El campo farmacia es obligatorio");
		}
		if (usuario == null) {
			throw new IllegalArgumentException("El campo usuario es obligatorio");
		}
	}

	public Integer getIdCompra() {
		return idCompra;
	}

	public String getNumeroFactura() {
		return numeroFactura;
	}

	public Laboratorio getLaboratorio() {
		return laboratorio;
	}

	public Farmacia getFarmacia() {
		return farmacia;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public String getEstado() {
		return estado;
	}

	public BigDecimal getTotal() {
		return total;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	@Override
	public String toString() {
		return "Compra [idCompra=" + idCompra + ", numeroFactura=" + numeroFactura + ", estado=" + estado + ", total=" + total + ", fecha=" + fecha + "]";
	}
}
