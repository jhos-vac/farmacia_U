package com.uisrael.farmacia.infraestructura.persistencia.jpa;

import java.io.Serializable;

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
@Table(name = "detalle_transferencia",
		uniqueConstraints = @UniqueConstraint(name = "uq_detalle_transferencia", columnNames = {"id_transferencia", "id_lote"}),
		check = @CheckConstraint(name = "ck_detalle_transferencia_cantidad", constraint = "cantidad > 0"))
public class DetalleTransferenciaJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_detalle_transferencia")
	private Integer idDetalleTransferencia;

	@ManyToOne
	@JoinColumn(name = "id_transferencia", nullable = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	private TransferenciaJpa transferencia;

	@ManyToOne
	@JoinColumn(name = "id_lote", nullable = false)
	private LoteJpa lote;

	@Column(name = "cantidad", nullable = false)
	private Integer cantidad;
}
