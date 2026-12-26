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
@Table(name = "transferencia",
		indexes = @Index(name = "ix_transferencia_destino", columnList = "id_farmacia_destino, estado"),
		check = {
				@CheckConstraint(name = "ck_transferencia_farmacias",
						constraint = "id_farmacia_origen <> id_farmacia_destino"),
				@CheckConstraint(name = "ck_transferencia_estado",
						constraint = "estado IN ('SOLICITADA','DESPACHADA','RECIBIDA','CANCELADA')"),
				@CheckConstraint(name = "ck_transferencia_peso", constraint = "peso_total_kg >= 0") })
public class TransferenciaJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_transferencia")
	private Integer idTransferencia;

	@Column(name = "codigo", length = 15, nullable = false, unique = true)
	private String codigo;

	@ManyToOne
	@JoinColumn(name = "id_farmacia_origen", nullable = false)
	private FarmaciaJpa farmaciaOrigen;

	@ManyToOne
	@JoinColumn(name = "id_farmacia_destino", nullable = false)
	private FarmaciaJpa farmaciaDestino;

	@ManyToOne
	@JoinColumn(name = "id_usuario_solicita", nullable = false)
	private UsuarioJpa usuarioSolicita;

	@ColumnDefault("'SOLICITADA'")
	@Column(name = "estado", length = 12, nullable = false)
	private String estado = "SOLICITADA";

	@ColumnDefault("0")
	@Column(name = "peso_total_kg", precision = 10, scale = 3, nullable = false)
	private BigDecimal pesoTotalKg = BigDecimal.ZERO;

	@CreationTimestamp
	@ColumnDefault("CURRENT_TIMESTAMP")
	@Column(name = "fecha_solicitud", nullable = false, updatable = false)
	private LocalDateTime fechaSolicitud;

	@Column(name = "fecha_recepcion")
	private LocalDateTime fechaRecepcion;
}
