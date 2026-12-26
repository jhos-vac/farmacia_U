package com.uisrael.farmacia.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDate;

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
@Table(name = "lote",
		uniqueConstraints = @UniqueConstraint(name = "uq_lote", columnNames = {"id_producto", "numero_lote"}),
		indexes = @Index(name = "ix_lote_vencimiento", columnList = "fecha_vencimiento"),
		check = @CheckConstraint(name = "ck_lote_fechas", constraint = "fecha_vencimiento > fecha_fabricacion"))
public class LoteJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_lote")
	private Integer idLote;

	@ManyToOne
	@JoinColumn(name = "id_producto", nullable = false)
	private ProductoJpa producto;

	@Column(name = "numero_lote", length = 30, nullable = false)
	private String numeroLote;

	@Column(name = "fecha_fabricacion", nullable = false)
	private LocalDate fechaFabricacion;

	@Column(name = "fecha_vencimiento", nullable = false)
	private LocalDate fechaVencimiento;
}
