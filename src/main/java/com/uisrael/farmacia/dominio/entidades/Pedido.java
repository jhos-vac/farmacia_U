package com.uisrael.farmacia.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Pedido {

	private final Integer idPedido;
	private final String numero;
	private final Cliente cliente;
	private final Farmacia farmacia;
	private final Usuario vendedor;
	private final String canal;
	private final Boolean requiereEntrega;
	private final String direccionEntrega;
	private final Zona zonaEntrega;
	private final String estado;
	private final BigDecimal subtotal;
	private final BigDecimal descuento;
	private final BigDecimal iva;
	private final BigDecimal total;
	private final BigDecimal pesoTotalKg;
	private final LocalDateTime fechaPedido;
	private final Usuario usuarioUltimoCambio;

	public Pedido(Integer idPedido, String numero, Cliente cliente, Farmacia farmacia, Usuario vendedor, String canal, Boolean requiereEntrega, String direccionEntrega, Zona zonaEntrega, String estado, BigDecimal subtotal, BigDecimal descuento, BigDecimal iva, BigDecimal total, BigDecimal pesoTotalKg, LocalDateTime fechaPedido, Usuario usuarioUltimoCambio) {

		validarParametros(cliente, farmacia, canal);
		if ("PRESENCIAL".equals(canal) && vendedor == null) {
			throw new IllegalArgumentException("Un pedido presencial debe tener vendedor");
		}
		if (Boolean.TRUE.equals(requiereEntrega) && (direccionEntrega == null || zonaEntrega == null)) {
			throw new IllegalArgumentException("Un pedido con entrega necesita dirección y zona de entrega");
		}

		this.idPedido = idPedido;
		this.numero = numero;
		this.cliente = cliente;
		this.farmacia = farmacia;
		this.vendedor = vendedor;
		this.canal = canal;
		this.requiereEntrega = requiereEntrega != null ? requiereEntrega : false;
		this.direccionEntrega = direccionEntrega;
		this.zonaEntrega = zonaEntrega;
		this.estado = estado != null ? estado : "REGISTRADO";
		this.subtotal = subtotal != null ? subtotal : BigDecimal.ZERO;
		this.descuento = descuento != null ? descuento : BigDecimal.ZERO;
		this.iva = iva != null ? iva : BigDecimal.ZERO;
		this.total = total != null ? total : BigDecimal.ZERO;
		this.pesoTotalKg = pesoTotalKg != null ? pesoTotalKg : BigDecimal.ZERO;
		this.fechaPedido = fechaPedido;
		this.usuarioUltimoCambio = usuarioUltimoCambio;
	}

	private void validarParametros(Cliente cliente, Farmacia farmacia, String canal) {
		if (cliente == null) {
			throw new IllegalArgumentException("El campo cliente es obligatorio");
		}
		if (farmacia == null) {
			throw new IllegalArgumentException("El campo farmacia es obligatorio");
		}
		if (canal == null || canal.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo canal es obligatorio");
		}
	}

	public Integer getIdPedido() {
		return idPedido;
	}

	public String getNumero() {
		return numero;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public Farmacia getFarmacia() {
		return farmacia;
	}

	public Usuario getVendedor() {
		return vendedor;
	}

	public String getCanal() {
		return canal;
	}

	public Boolean getRequiereEntrega() {
		return requiereEntrega;
	}

	public String getDireccionEntrega() {
		return direccionEntrega;
	}

	public Zona getZonaEntrega() {
		return zonaEntrega;
	}

	public String getEstado() {
		return estado;
	}

	public BigDecimal getSubtotal() {
		return subtotal;
	}

	public BigDecimal getDescuento() {
		return descuento;
	}

	public BigDecimal getIva() {
		return iva;
	}

	public BigDecimal getTotal() {
		return total;
	}

	public BigDecimal getPesoTotalKg() {
		return pesoTotalKg;
	}

	public LocalDateTime getFechaPedido() {
		return fechaPedido;
	}

	public Usuario getUsuarioUltimoCambio() {
		return usuarioUltimoCambio;
	}

	@Override
	public String toString() {
		return "Pedido [idPedido=" + idPedido + ", numero=" + numero + ", canal=" + canal + ", requiereEntrega=" + requiereEntrega + ", direccionEntrega=" + direccionEntrega + ", estado=" + estado + ", subtotal=" + subtotal + ", descuento=" + descuento + ", iva=" + iva + ", total=" + total + ", pesoTotalKg=" + pesoTotalKg + ", fechaPedido=" + fechaPedido + "]";
	}
}
