package com.uisrael.farmacia.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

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
@Table(name = "detalle_compra",
		uniqueConstraints = @UniqueConstraint(name = "uq_detalle_compra", columnNames = {"id_compra", "id_lote"}),
		check = {
				@CheckConstraint(name = "ck_detalle_compra_cantidad", constraint = "cantidad > 0"),
				@CheckConstraint(name = "ck_detalle_compra_costo", constraint = "costo_unitario > 0") })
public class DetalleCompraJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_detalle_compra")
	private Integer idDetalleCompra;

	@ManyToOne
	@JoinColumn(name = "id_compra", nullable = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	private CompraJpa compra;

	@ManyToOne
	@JoinColumn(name = "id_lote", nullable = false)
	private LoteJpa lote;

	@Column(name = "cantidad", nullable = false)
	private Integer cantidad;

	@Column(name = "costo_unitario", nullable = false, precision = 10, scale = 2)
	private BigDecimal costoUnitario;
}
