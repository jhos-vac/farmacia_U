package com.uisrael.farmacia.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "zona",
		uniqueConstraints = @UniqueConstraint(name = "uq_zona", columnNames = {"nombre", "ciudad"}))
public class ZonaJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_zona")
	private Integer idZona;

	@Column(name = "nombre", length = 60, nullable = false)
	private String nombre;

	@Column(name = "ciudad", length = 60, nullable = false)
	private String ciudad;
}
