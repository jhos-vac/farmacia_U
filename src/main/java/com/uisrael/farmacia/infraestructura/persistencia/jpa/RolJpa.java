package com.uisrael.farmacia.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "rol")
public class RolJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_rol")
	private Integer idRol;

	@Column(name = "nombre", length = 40, nullable = false, unique = true)
	private String nombre;

	@Column(name = "descripcion", length = 200)
	private String descripcion;

	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(name = "rol_permiso",
			joinColumns = @JoinColumn(name = "id_rol"),
			inverseJoinColumns = @JoinColumn(name = "id_permiso"))
	private Set<PermisoJpa> permisos = new HashSet<>();
}
