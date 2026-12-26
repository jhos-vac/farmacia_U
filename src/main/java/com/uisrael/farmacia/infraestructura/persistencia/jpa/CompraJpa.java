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
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "compra",
		uniqueConstraints = @UniqueConstraint(name = "uq_compra_factura", columnNames = {"id_laboratorio", "numero_factura"}),
		indexes = @Index(name = "ix_compra_laboratorio", columnList = "id_laboratorio"),
		check = {
				@CheckConstraint(name = "ck_compra_estado",
						constraint = "estado IN ('REGISTRADA','RECIBIDA','ANULADA')"),
				@CheckConstraint(name = "ck_compra_total", constraint = "total >= 0") })
public class CompraJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_compra")
	private Integer idCompra;

	@Column(name = "numero_factura", length = 20, nullable = false)
	private String numeroFactura;

	@ManyToOne
	@JoinColumn(name = "id_laboratorio", nullable = false)
	private LaboratorioJpa laboratorio;

	@ManyToOne
	@JoinColumn(name = "id_farmacia", nullable = false)
	private FarmaciaJpa farmacia;

	@ManyToOne
	@JoinColumn(name = "id_usuario", nullable = false)
	private UsuarioJpa usuario;

	@ColumnDefault("'REGISTRADA'")
	@Column(name = "estado", length = 10, nullable = false)
	private String estado = "REGISTRADA";

	@ColumnDefault("0")
	@Column(name = "total", nullable = false, precision = 12, scale = 2)
	private BigDecimal total = BigDecimal.ZERO;

	@CreationTimestamp
	@ColumnDefault("CURRENT_TIMESTAMP")
	@Column(name = "fecha", nullable = false, updatable = false)
	private LocalDateTime fecha;
}
