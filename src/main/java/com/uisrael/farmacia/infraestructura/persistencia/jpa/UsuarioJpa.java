package com.uisrael.farmacia.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "usuario",
		check = {
				@CheckConstraint(name = "ck_usuario_cedula", constraint = "cedula ~ '^[0-9]{10}$'"),
				@CheckConstraint(name = "ck_usuario_correo", constraint = "correo LIKE '%_@_%._%'") })
public class UsuarioJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_usuario")
	private Integer idUsuario;

	@ManyToOne
	@JoinColumn(name = "id_rol", nullable = false)
	private RolJpa rol;

	@ManyToOne
	@JoinColumn(name = "id_farmacia")
	private FarmaciaJpa farmacia;

	@Column(name = "cedula", length = 10, nullable = false, unique = true)
	private String cedula;

	@Column(name = "nombres", length = 80, nullable = false)
	private String nombres;

	@Column(name = "apellidos", length = 80, nullable = false)
	private String apellidos;

	@Column(name = "correo", length = 120, nullable = false, unique = true)
	private String correo;

	@Column(name = "username", length = 40, nullable = false, unique = true)
	private String username;

	@Column(name = "password_hash", length = 100, nullable = false)
	private String passwordHash;

	@ColumnDefault("true")
	@Column(name = "activo", nullable = false)
	private Boolean activo = true;

	@CreationTimestamp
	@ColumnDefault("CURRENT_TIMESTAMP")
	@Column(name = "fecha_creacion", nullable = false, updatable = false)
	private LocalDateTime fechaCreacion;
}
