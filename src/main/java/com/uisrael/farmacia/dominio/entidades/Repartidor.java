package com.uisrael.farmacia.dominio.entidades;

public class Repartidor {

	private final Integer idRepartidor;
	private final Usuario usuario;
	private final String licencia;
	private final Boolean disponible;

	public Repartidor(Integer idRepartidor, Usuario usuario, String licencia, Boolean disponible) {

		validarParametros(usuario, licencia);

		this.idRepartidor = idRepartidor;
		this.usuario = usuario;
		this.licencia = licencia;
		this.disponible = disponible != null ? disponible : true;
	}
	
	private void validarParametros(Usuario usuario, String licencia) {
		if (usuario == null) {
			throw new IllegalArgumentException("El campo usuario es obligatorio");
		}
		if (licencia == null || licencia.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo licencia es obligatorio");
		}
	}

	public Integer getIdRepartidor() {
		return idRepartidor;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public String getLicencia() {
		return licencia;
	}

	public Boolean getDisponible() {
		return disponible;
	}

	@Override
	public String toString() {
		return "Repartidor [idRepartidor=" + idRepartidor + ", licencia=" + licencia + ", disponible=" + disponible + "]";
	}
}
