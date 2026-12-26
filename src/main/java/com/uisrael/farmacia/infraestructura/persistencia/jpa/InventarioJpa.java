package com.uisrael.farmacia.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.UpdateTimestamp;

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
@Table(name = "inventario",
		uniqueConstraints = @UniqueConstraint(name = "uq_inventario", columnNames = {"id_farmacia", "id_lote"}),
		indexes = @Index(name = "ix_inventario_lote", columnList = "id_lote"),
		check = @CheckConstraint(name = "ck_inventario_cantidad", constraint = "cantidad >= 0"))
public class InventarioJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_inventario")
	private Integer idInventario;

	@ManyToOne
	@JoinColumn(name = "id_farmacia", nullable = false)
	private FarmaciaJpa farmacia;

	@ManyToOne
	@JoinColumn(name = "id_lote", nullable = false)
	private LoteJpa lote;

	@ColumnDefault("0")
	@Column(name = "cantidad", nullable = false)
	private Integer cantidad = 0;

	@UpdateTimestamp
	@ColumnDefault("CURRENT_TIMESTAMP")
	@Column(name = "fecha_actualizacion", nullable = false)
	private LocalDateTime fechaActualizacion;
}
