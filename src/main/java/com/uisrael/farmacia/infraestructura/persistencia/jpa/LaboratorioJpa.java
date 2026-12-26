package com.uisrael.farmacia.infraestructura.persistencia.jpa;

import java.io.Serializable;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "laboratorio",
		check = @CheckConstraint(name = "ck_laboratorio_ruc", constraint = "ruc ~ '^[0-9]{13}$'"))
public class LaboratorioJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_laboratorio")
	private Integer idLaboratorio;

	@Column(name = "ruc", length = 13, nullable = false, unique = true)
	private String ruc;

	@Column(name = "nombre", length = 100, nullable = false)
	private String nombre;

	@Column(name = "telefono", length = 15)
	private String telefono;

	@Column(name = "correo", length = 120)
	private String correo;

	@Column(name = "direccion", length = 200)
	private String direccion;

	@ColumnDefault("true")
	@Column(name = "activo", nullable = false)
	private Boolean activo = true;
}
