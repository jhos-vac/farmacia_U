package com.uisrael.farmacia.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Ruta {

	private final Integer idRuta;
	private final String codigo;
	private final LocalDate fecha;
	private final Zona zona;
	private final Farmacia farmaciaOrigen;
	private final Vehiculo vehiculo;
	private final Repartidor repartidor;
	private final String estado;
	private final BigDecimal cargaKg;

	public Ruta(Integer idRuta, String codigo, LocalDate fecha, Zona zona, Farmacia farmaciaOrigen, Vehiculo vehiculo, Repartidor repartidor, String estado, BigDecimal cargaKg) {

		validarParametros(codigo, fecha, zona, farmaciaOrigen, vehiculo, repartidor);

		this.idRuta = idRuta;
		this.codigo = codigo;
		this.fecha = fecha;
		this.zona = zona;
		this.farmaciaOrigen = farmaciaOrigen;
		this.vehiculo = vehiculo;
		this.repartidor = repartidor;
		this.estado = estado != null ? estado : "PLANIFICADA";
		this.cargaKg = cargaKg != null ? cargaKg : BigDecimal.ZERO;
	}

	private void validarParametros(String codigo, LocalDate fecha, Zona zona, Farmacia farmaciaOrigen, Vehiculo vehiculo, Repartidor repartidor) {
		if (codigo == null || codigo.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo codigo es obligatorio");
		}
		if (fecha == null) {
			throw new IllegalArgumentException("El campo fecha es obligatorio");
		}
		if (zona == null) {
			throw new IllegalArgumentException("El campo zona es obligatorio");
		}
		if (farmaciaOrigen == null) {
			throw new IllegalArgumentException("El campo farmacia origen es obligatorio");
		}
		if (vehiculo == null) {
			throw new IllegalArgumentException("El campo vehiculo es obligatorio");
		}
		if (repartidor == null) {
			throw new IllegalArgumentException("El campo repartidor es obligatorio");
		}
	}

	public Integer getIdRuta() {
		return idRuta;
	}

	public String getCodigo() {
		return codigo;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public Zona getZona() {
		return zona;
	}

	public Farmacia getFarmaciaOrigen() {
		return farmaciaOrigen;
	}

	public Vehiculo getVehiculo() {
		return vehiculo;
	}

	public Repartidor getRepartidor() {
		return repartidor;
	}

	public String getEstado() {
		return estado;
	}

	public BigDecimal getCargaKg() {
		return cargaKg;
	}

	@Override
	public String toString() {
		return "Ruta [idRuta=" + idRuta + ", codigo=" + codigo + ", fecha=" + fecha + ", estado=" + estado + ", cargaKg=" + cargaKg + "]";
	}
}
