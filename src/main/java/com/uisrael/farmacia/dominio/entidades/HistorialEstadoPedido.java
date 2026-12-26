package com.uisrael.farmacia.dominio.entidades;

import java.time.LocalDateTime;

public class HistorialEstadoPedido {

	private final Integer idHistorial;
	private final Pedido pedido;
	private final String estadoAnterior;
	private final String estadoNuevo;
	private final Usuario usuario;
	private final LocalDateTime fecha;
	private final String observacion;

	public HistorialEstadoPedido(Integer idHistorial, Pedido pedido, String estadoAnterior, String estadoNuevo, Usuario usuario, LocalDateTime fecha, String observacion) {

		validarParametros(pedido, estadoNuevo);

		this.idHistorial = idHistorial;
		this.pedido = pedido;
		this.estadoAnterior = estadoAnterior;
		this.estadoNuevo = estadoNuevo;
		this.usuario = usuario;
		this.fecha = fecha;
		this.observacion = observacion;
	}

	private void validarParametros(Pedido pedido, String estadoNuevo) {
		if (pedido == null) {
			throw new IllegalArgumentException("El campo pedido es obligatorio");
		}
		if (estadoNuevo == null || estadoNuevo.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo estado nuevo es obligatorio");
		}
	}

	public Integer getIdHistorial() {
		return idHistorial;
	}

	public Pedido getPedido() {
		return pedido;
	}

	public String getEstadoAnterior() {
		return estadoAnterior;
	}

	public String getEstadoNuevo() {
		return estadoNuevo;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public String getObservacion() {
		return observacion;
	}

	@Override
	public String toString() {
		return "HistorialEstadoPedido [idHistorial=" + idHistorial + ", estadoAnterior=" + estadoAnterior + ", estadoNuevo=" + estadoNuevo + ", fecha=" + fecha + ", observacion=" + observacion + "]";
	}
}
