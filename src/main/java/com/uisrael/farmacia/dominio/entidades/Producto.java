package com.uisrael.farmacia.dominio.entidades;

import java.math.BigDecimal;

public class Producto {

	private final Integer idProducto;
	private final String codigo;
	private final String nombre;
	private final String descripcion;
	private final String tipo;
	private final Categoria categoria;
	private final Laboratorio laboratorio;
	private final BigDecimal precioVenta;
	private final Boolean grabaIva;
	private final Boolean requiereReceta;
	private final BigDecimal pesoKg;
	private final Integer stockMinimo;
	private final Boolean activo;

	public Producto(Integer idProducto, String codigo, String nombre, String descripcion, String tipo, Categoria categoria, Laboratorio laboratorio, BigDecimal precioVenta, Boolean grabaIva, Boolean requiereReceta, BigDecimal pesoKg, Integer stockMinimo, Boolean activo) {

		validarParametros(codigo, nombre, tipo, categoria, laboratorio, precioVenta);

		this.idProducto = idProducto;
		this.codigo = codigo;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.tipo = tipo;
		this.categoria = categoria;
		this.laboratorio = laboratorio;
		this.precioVenta = precioVenta;
		this.grabaIva = grabaIva != null ? grabaIva : false;
		this.requiereReceta = requiereReceta != null ? requiereReceta : false;
		this.pesoKg = pesoKg != null ? pesoKg : new BigDecimal("0.100");
		this.stockMinimo = stockMinimo != null ? stockMinimo : 10;
		this.activo = activo != null ? activo : true;
	}

	private void validarParametros(String codigo, String nombre, String tipo, Categoria categoria, Laboratorio laboratorio, BigDecimal precioVenta) {
		if (codigo == null || codigo.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo codigo es obligatorio");
		}
		if (nombre == null || nombre.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo nombre es obligatorio");
		}
		if (tipo == null || tipo.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo tipo es obligatorio");
		}
		if (categoria == null) {
			throw new IllegalArgumentException("El campo categoria es obligatorio");
		}
		if (laboratorio == null) {
			throw new IllegalArgumentException("El campo laboratorio es obligatorio");
		}
		if (precioVenta == null) {
			throw new IllegalArgumentException("El campo precio venta es obligatorio");
		}
	}

	public Integer getIdProducto() {
		return idProducto;
	}

	public String getCodigo() {
		return codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public String getTipo() {
		return tipo;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public Laboratorio getLaboratorio() {
		return laboratorio;
	}

	public BigDecimal getPrecioVenta() {
		return precioVenta;
	}

	public Boolean getGrabaIva() {
		return grabaIva;
	}

	public Boolean getRequiereReceta() {
		return requiereReceta;
	}

	public BigDecimal getPesoKg() {
		return pesoKg;
	}

	public Integer getStockMinimo() {
		return stockMinimo;
	}

	public Boolean getActivo() {
		return activo;
	}

	@Override
	public String toString() {
		return "Producto [idProducto=" + idProducto + ", codigo=" + codigo + ", nombre=" + nombre + ", descripcion=" + descripcion + ", tipo=" + tipo + ", precioVenta=" + precioVenta + ", grabaIva=" + grabaIva + ", requiereReceta=" + requiereReceta + ", pesoKg=" + pesoKg + ", stockMinimo=" + stockMinimo + ", activo=" + activo + "]";
	}
}
