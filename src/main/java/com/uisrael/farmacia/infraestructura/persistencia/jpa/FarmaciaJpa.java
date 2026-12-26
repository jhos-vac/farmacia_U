package com.uisrael.farmacia.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;

import org.hibernate.annotations.ColumnDefault;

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
@Table(name = "farmacia")
public class FarmaciaJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_farmacia")
	private Integer idFarmacia;

	@Column(name = "codigo", length = 10, nullable = false, unique = true)
	private String codigo;

	@Column(name = "nombre", length = 100, nullable = false)
	private String nombre;

	@Column(name = "direccion", length = 200, nullable = false)
	private String direccion;

	@Column(name = "telefono", length = 15)
	private String telefono;

	@ManyToOne
	@JoinColumn(name = "id_zona", nullable = false)
	private ZonaJpa zona;

	@Column(name = "latitud", precision = 9, scale = 6)
	private BigDecimal latitud;

	@Column(name = "longitud", precision = 9, scale = 6)
	private BigDecimal longitud;

	@ManyToOne
	@JoinColumn(name = "id_responsable")
	private UsuarioJpa responsable;

	@ColumnDefault("true")
	@Column(name = "activo", nullable = false)
	private Boolean activo = true;
}
