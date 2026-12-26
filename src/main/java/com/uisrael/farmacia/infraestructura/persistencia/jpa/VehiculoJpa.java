package com.uisrael.farmacia.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "vehiculo",
		check = {
				@CheckConstraint(name = "ck_vehiculo_tipo", constraint = "tipo IN ('MOTO','FURGONETA','CAMION')"),
				@CheckConstraint(name = "ck_vehiculo_cap", constraint = "capacidad_kg > 0"),
				@CheckConstraint(name = "ck_vehiculo_estado",
						constraint = "estado IN ('DISPONIBLE','EN_RUTA','MANTENIMIENTO')") })
public class VehiculoJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_vehiculo")
	private Integer idVehiculo;

	@Column(name = "placa", length = 8, nullable = false, unique = true)
	private String placa;

	@Column(name = "tipo", length = 20, nullable = false)
	private String tipo;

	@Column(name = "capacidad_kg", precision = 8, scale = 2, nullable = false)
	private BigDecimal capacidadKg;

	@ColumnDefault("'DISPONIBLE'")
	@Column(name = "estado", length = 15, nullable = false)
	private String estado = "DISPONIBLE";
}
