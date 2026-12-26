package com.uisrael.farmacia.dominio.entidades;

import java.math.BigDecimal;

public class Vehiculo {

	private final Integer idVehiculo;
	private final String placa;
	private final String tipo;
	private final BigDecimal capacidadKg;
	private final String estado;

	public Vehiculo(Integer idVehiculo, String placa, String tipo, BigDecimal capacidadKg, String estado) {

		validarParametros(placa, tipo, capacidadKg);

		this.idVehiculo = idVehiculo;
		this.placa = placa;
		this.tipo = tipo;
		this.capacidadKg = capacidadKg;
		this.estado = estado != null ? estado : "DISPONIBLE";
	}

	private void validarParametros(String placa, String tipo, BigDecimal capacidadKg) {
		if (placa == null || placa.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo placa es obligatorio");
		}
		if (tipo == null || tipo.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo tipo es obligatorio");
		}
		if (capacidadKg == null) {
			throw new IllegalArgumentException("El campo capacidad kg es obligatorio");
		}
	}

	public Integer getIdVehiculo() {
		return idVehiculo;
	}

	public String getPlaca() {
		return placa;
	}

	public String getTipo() {
		return tipo;
	}

	public BigDecimal getCapacidadKg() {
		return capacidadKg;
	}

	public String getEstado() {
		return estado;
	}

	@Override
	public String toString() {
		return "Vehiculo [idVehiculo=" + idVehiculo + ", placa=" + placa + ", tipo=" + tipo + ", capacidadKg=" + capacidadKg + ", estado=" + estado + "]";
	}
}
