package com.uisrael.farmacia.infraestructura.persistencia.jpa;

import java.io.Serializable;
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
@Table(name = "movimiento_inventario",
		indexes = @Index(name = "ix_movimiento_farm_fecha", columnList = "id_farmacia, fecha"),
		check = {
				@CheckConstraint(name = "ck_movimiento_tipo",
						constraint = "tipo IN ('ENTRADA_COMPRA','DEVOLUCION','AJUSTE_POSITIVO','TRANSFERENCIA_ENTRADA',"
								+ "'SALIDA_VENTA','AJUSTE_NEGATIVO','TRANSFERENCIA_SALIDA','BAJA_VENCIMIENTO')"),
				@CheckConstraint(name = "ck_movimiento_cantidad", constraint = "cantidad > 0"),
				@CheckConstraint(name = "ck_movimiento_origen",
						constraint = "(tipo = 'ENTRADA_COMPRA') = (id_compra IS NOT NULL) "
								+ "AND (tipo IN ('TRANSFERENCIA_ENTRADA','TRANSFERENCIA_SALIDA')) = (id_transferencia IS NOT NULL) "
								+ "AND (tipo <> 'SALIDA_VENTA' OR id_pedido IS NOT NULL) "
								+ "AND (id_pedido IS NULL OR tipo IN ('SALIDA_VENTA','DEVOLUCION'))") })
public class MovimientoInventarioJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_movimiento")
	private Integer idMovimiento;

	@ManyToOne
	@JoinColumn(name = "id_farmacia", nullable = false)
	private FarmaciaJpa farmacia;

	@ManyToOne
	@JoinColumn(name = "id_lote", nullable = false)
	private LoteJpa lote;

	@Column(name = "tipo", length = 25, nullable = false)
	private String tipo;

	@Column(name = "cantidad", nullable = false)
	private Integer cantidad;

	@ManyToOne
	@JoinColumn(name = "id_usuario", nullable = false)
	private UsuarioJpa usuario;

	@ManyToOne
	@JoinColumn(name = "id_pedido")
	private PedidoJpa pedido;

	@ManyToOne
	@JoinColumn(name = "id_compra")
	private CompraJpa compra;

	@ManyToOne
	@JoinColumn(name = "id_transferencia")
	private TransferenciaJpa transferencia;

	@Column(name = "observacion", length = 200)
	private String observacion;

	@CreationTimestamp
	@ColumnDefault("CURRENT_TIMESTAMP")
	@Column(name = "fecha", nullable = false, updatable = false)
	private LocalDateTime fecha;
}
