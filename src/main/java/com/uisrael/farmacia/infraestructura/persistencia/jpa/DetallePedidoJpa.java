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
@Table(name = "detalle_pedido",
		uniqueConstraints = @UniqueConstraint(name = "uq_detalle", columnNames = {"id_pedido", "id_lote"}),
		indexes = @Index(name = "ix_detalle_pedido", columnList = "id_pedido"),
		check = {
				@CheckConstraint(name = "ck_detalle_cantidad", constraint = "cantidad > 0"),
				@CheckConstraint(name = "ck_detalle_precio", constraint = "precio_unitario > 0") })
public class DetallePedidoJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_detalle")
	private Integer idDetalle;

	@ManyToOne
	@JoinColumn(name = "id_pedido", nullable = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	private PedidoJpa pedido;

	@ManyToOne
	@JoinColumn(name = "id_lote", nullable = false)
	private LoteJpa lote;

	@Column(name = "cantidad", nullable = false)
	private Integer cantidad;

	@Column(name = "precio_unitario", nullable = false, precision = 10, scale = 2)
	private BigDecimal precioUnitario;

	@Column(name = "subtotal", precision = 12, scale = 2)
	private BigDecimal subtotal;
}
