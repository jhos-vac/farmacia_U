package com.uisrael.farmacia.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "historial_estado_pedido")
public class HistorialEstadoPedidoJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_historial")
	private Integer idHistorial;

	@ManyToOne
	@JoinColumn(name = "id_pedido", nullable = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	private PedidoJpa pedido;

	@Column(name = "estado_anterior", length = 15)
	private String estadoAnterior;

	@Column(name = "estado_nuevo", length = 15, nullable = false)
	private String estadoNuevo;

	@ManyToOne
	@JoinColumn(name = "id_usuario")
	private UsuarioJpa usuario;

	@CreationTimestamp
	@ColumnDefault("CURRENT_TIMESTAMP")
	@Column(name = "fecha", nullable = false, updatable = false)
	private LocalDateTime fecha;

	@Column(name = "observacion", length = 200)
	private String observacion;
}
