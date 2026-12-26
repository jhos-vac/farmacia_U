package com.uisrael.farmacia.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "ruta",
		uniqueConstraints = {
				@UniqueConstraint(name = "uq_ruta_vehiculo_dia", columnNames = {"id_vehiculo", "fecha"}),
				@UniqueConstraint(name = "uq_ruta_repartidor_dia", columnNames = {"id_repartidor", "fecha"}) },
		check = {
				@CheckConstraint(name = "ck_ruta_estado",
						constraint = "estado IN ('PLANIFICADA','EN_CURSO','FINALIZADA','CANCELADA')"),
				@CheckConstraint(name = "ck_ruta_carga", constraint = "carga_kg >= 0") })
public class RutaJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_ruta")
	private Integer idRuta;

	@Column(name = "codigo", length = 15, nullable = false, unique = true)
	private String codigo;

	@Column(name = "fecha", nullable = false)
	private LocalDate fecha;

	@ManyToOne
	@JoinColumn(name = "id_zona", nullable = false)
	private ZonaJpa zona;

	@ManyToOne
	@JoinColumn(name = "id_farmacia_origen", nullable = false)
	private FarmaciaJpa farmaciaOrigen;

	@ManyToOne
	@JoinColumn(name = "id_vehiculo", nullable = false)
	private VehiculoJpa vehiculo;

	@ManyToOne
	@JoinColumn(name = "id_repartidor", nullable = false)
	private RepartidorJpa repartidor;

	@ColumnDefault("'PLANIFICADA'")
	@Column(name = "estado", length = 15, nullable = false)
	private String estado = "PLANIFICADA";

	@ColumnDefault("0")
	@Column(name = "carga_kg", precision = 10, scale = 3, nullable = false)
	private BigDecimal cargaKg = BigDecimal.ZERO;
}
