package com.uisrael.farmacia.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transferencia {

	private final Integer idTransferencia;
	private final String codigo;
	private final Farmacia farmaciaOrigen;
	private final Farmacia farmaciaDestino;
	private final Usuario usuarioSolicita;
	private final String estado;
	private final BigDecimal pesoTotalKg;
	private final LocalDateTime fechaSolicitud;
	private final LocalDateTime fechaRecepcion;

	public Transferencia(Integer idTransferencia, String codigo, Farmacia farmaciaOrigen, Farmacia farmaciaDestino, Usuario usuarioSolicita, String estado, BigDecimal pesoTotalKg, LocalDateTime fechaSolicitud, LocalDateTime fechaRecepcion) {

		validarParametros(codigo, farmaciaOrigen, farmaciaDestino, usuarioSolicita);
		if (farmaciaOrigen.getIdFarmacia() != null
				&& farmaciaOrigen.getIdFarmacia().equals(farmaciaDestino.getIdFarmacia())) {
			throw new IllegalArgumentException("La farmacia de origen y la de destino deben ser distintas");
		}

		this.idTransferencia = idTransferencia;
		this.codigo = codigo;
		this.farmaciaOrigen = farmaciaOrigen;
		this.farmaciaDestino = farmaciaDestino;
		this.usuarioSolicita = usuarioSolicita;
		this.estado = estado != null ? estado : "SOLICITADA";
		this.pesoTotalKg = pesoTotalKg != null ? pesoTotalKg : BigDecimal.ZERO;
		this.fechaSolicitud = fechaSolicitud;
		this.fechaRecepcion = fechaRecepcion;
	}

	private void validarParametros(String codigo, Farmacia farmaciaOrigen, Farmacia farmaciaDestino, Usuario usuarioSolicita) {
		if (codigo == null || codigo.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo codigo es obligatorio");
		}
		if (farmaciaOrigen == null) {
			throw new IllegalArgumentException("El campo farmacia origen es obligatorio");
		}
		if (farmaciaDestino == null) {
			throw new IllegalArgumentException("El campo farmacia destino es obligatorio");
		}
		if (usuarioSolicita == null) {
			throw new IllegalArgumentException("El campo usuario solicita es obligatorio");
		}
	}

	public Integer getIdTransferencia() {
		return idTransferencia;
	}

	public String getCodigo() {
		return codigo;
	}

	public Farmacia getFarmaciaOrigen() {
		return farmaciaOrigen;
	}

	public Farmacia getFarmaciaDestino() {
		return farmaciaDestino;
	}

	public Usuario getUsuarioSolicita() {
		return usuarioSolicita;
	}

	public String getEstado() {
		return estado;
	}

	public BigDecimal getPesoTotalKg() {
		return pesoTotalKg;
	}

	public LocalDateTime getFechaSolicitud() {
		return fechaSolicitud;
	}

	public LocalDateTime getFechaRecepcion() {
		return fechaRecepcion;
	}

	@Override
	public String toString() {
		return "Transferencia [idTransferencia=" + idTransferencia + ", codigo=" + codigo + ", estado=" + estado + ", pesoTotalKg=" + pesoTotalKg + ", fechaSolicitud=" + fechaSolicitud + ", fechaRecepcion=" + fechaRecepcion + "]";
	}
}
