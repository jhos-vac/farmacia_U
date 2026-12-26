package com.uisrael.farmacia.dominio.entidades;

import java.time.LocalDateTime;

public class Usuario {

	private final Integer idUsuario;
	private final Rol rol;
	private final Farmacia farmacia;
	private final String cedula;
	private final String nombres;
	private final String apellidos;
	private final String correo;
	private final String username;
	private final String passwordHash;
	private final Boolean activo;
	private final LocalDateTime fechaCreacion;

	public Usuario(Integer idUsuario, Rol rol, Farmacia farmacia, String cedula, String nombres, String apellidos, String correo, String username, String passwordHash, Boolean activo, LocalDateTime fechaCreacion) {

		validarParametros(rol, cedula, nombres, apellidos, correo, username, passwordHash);
		if (!cedula.matches("^[0-9]{10}$")) {
			throw new IllegalArgumentException("La cédula debe tener 10 dígitos");
		}
		if (!correo.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
			throw new IllegalArgumentException("Correo inválido");
		}

		this.idUsuario = idUsuario;
		this.rol = rol;
		this.farmacia = farmacia;
		this.cedula = cedula;
		this.nombres = nombres;
		this.apellidos = apellidos;
		this.correo = correo;
		this.username = username;
		this.passwordHash = passwordHash;
		this.activo = activo != null ? activo : true;
		this.fechaCreacion = fechaCreacion;
	}

	private void validarParametros(Rol rol, String cedula, String nombres, String apellidos, String correo, String username, String passwordHash) {
		if (rol == null) {
			throw new IllegalArgumentException("El campo rol es obligatorio");
		}
		if (cedula == null || cedula.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo cedula es obligatorio");
		}
		if (nombres == null || nombres.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo nombres es obligatorio");
		}
		if (apellidos == null || apellidos.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo apellidos es obligatorio");
		}
		if (correo == null || correo.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo correo es obligatorio");
		}
		if (username == null || username.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo username es obligatorio");
		}
		if (passwordHash == null || passwordHash.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo password hash es obligatorio");
		}
	}

	public Integer getIdUsuario() {
		return idUsuario;
	}

	public Rol getRol() {
		return rol;
	}

	public Farmacia getFarmacia() {
		return farmacia;
	}

	public String getCedula() {
		return cedula;
	}

	public String getNombres() {
		return nombres;
	}

	public String getApellidos() {
		return apellidos;
	}

	public String getCorreo() {
		return correo;
	}

	public String getUsername() {
		return username;
	}

	public String getPasswordHash() {
		return passwordHash;
	}

	public Boolean getActivo() {
		return activo;
	}

	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}

	@Override
	public String toString() {
		return "Usuario [idUsuario=" + idUsuario + ", cedula=" + cedula + ", nombres=" + nombres + ", apellidos=" + apellidos + ", correo=" + correo + ", username=" + username + ", passwordHash=" + passwordHash + ", activo=" + activo + ", fechaCreacion=" + fechaCreacion + "]";
	}
}
