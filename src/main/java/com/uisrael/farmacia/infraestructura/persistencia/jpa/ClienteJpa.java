package com.uisrael.farmacia.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "cliente",
		indexes = @Index(name = "ix_cliente_segmento", columnList = "id_segmento"),
		check = {
				@CheckConstraint(name = "ck_cliente_tipo",
						constraint = "tipo IN ('PARTICULAR','EMPRESA')"),
				@CheckConstraint(name = "ck_cliente_identificacion",
						constraint = "(tipo = 'PARTICULAR' AND identificacion ~ '^[0-9]{10}$') OR "
								+ "(tipo = 'EMPRESA' AND identificacion ~ '^[0-9]{13}$')") })
public class ClienteJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_cliente")
	private Integer idCliente;

	@Column(name = "tipo", length = 10, nullable = false)
	private String tipo;

	@Column(name = "identificacion", length = 13, nullable = false, unique = true)
	private String identificacion;

	@Column(name = "nombre", length = 150, nullable = false)
	private String nombre;

	@Column(name = "correo", length = 120)
	private String correo;

	@Column(name = "telefono", length = 15)
	private String telefono;

	@Column(name = "direccion", length = 200, nullable = false)
	private String direccion;

	@ManyToOne
	@JoinColumn(name = "id_zona", nullable = false)
	private ZonaJpa zona;

	@Column(name = "latitud", precision = 9, scale = 6)
	private BigDecimal latitud;

	@Column(name = "longitud", precision = 9, scale = 6)
	private BigDecimal longitud;

	@ManyToOne
	@JoinColumn(name = "id_segmento", nullable = false)
	private SegmentoClienteJpa segmento;

	@CreationTimestamp
	@ColumnDefault("CURRENT_TIMESTAMP")
	@Column(name = "fecha_registro", nullable = false, updatable = false)
	private LocalDateTime fechaRegistro;

	@ColumnDefault("true")
	@Column(name = "activo", nullable = false)
	private Boolean activo = true;
}
