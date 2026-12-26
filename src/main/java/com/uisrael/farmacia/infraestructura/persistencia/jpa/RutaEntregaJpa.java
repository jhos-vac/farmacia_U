package com.uisrael.farmacia.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@Table(name = "ruta_entrega",
		uniqueConstraints = {
				@UniqueConstraint(name = "uq_ruta_orden", columnNames = {"id_ruta", "orden_entrega"}),
				@UniqueConstraint(name = "uq_ruta_pedido", columnNames = {"id_ruta", "id_pedido"}),
				@UniqueConstraint(name = "uq_ruta_transferencia", columnNames = {"id_ruta", "id_transferencia"}) },
		indexes = {
				@Index(name = "ix_ruta_entrega_pedido", columnList = "id_pedido"),
				@Index(name = "ix_ruta_entrega_transf", columnList = "id_transferencia") },
		check = {
				@CheckConstraint(name = "ck_ruta_orden", constraint = "orden_entrega > 0"),
				@CheckConstraint(name = "ck_ruta_destino", constraint = "num_nonnulls(id_pedido, id_transferencia) = 1") })
public class RutaEntregaJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_entrega")
	private Integer idEntrega;

	@ManyToOne
	@JoinColumn(name = "id_ruta", nullable = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	private RutaJpa ruta;

	@ManyToOne
	@JoinColumn(name = "id_pedido")
	private PedidoJpa pedido;

	@ManyToOne
	@JoinColumn(name = "id_transferencia")
	private TransferenciaJpa transferencia;

	@Column(name = "orden_entrega", nullable = false)
	private Short ordenEntrega;

	@Column(name = "fecha_entrega")
	private LocalDateTime fechaEntrega;
}
