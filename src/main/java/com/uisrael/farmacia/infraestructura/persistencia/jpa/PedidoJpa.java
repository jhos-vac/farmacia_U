package com.uisrael.farmacia.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Generated;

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
@Table(name = "pedido",
		indexes = {
				@Index(name = "ix_pedido_cliente", columnList = "id_cliente"),
				@Index(name = "ix_pedido_estado", columnList = "estado") },
		check = {
				@CheckConstraint(name = "ck_pedido_canal", constraint = "canal IN ('PRESENCIAL','EN_LINEA')"),
				@CheckConstraint(name = "ck_pedido_vendedor", constraint = "canal = 'EN_LINEA' OR id_vendedor IS NOT NULL"),
				@CheckConstraint(name = "ck_pedido_estado",
						constraint = "estado IN ('REGISTRADO','CONFIRMADO','EN_PREPARACION','DESPACHADO','ENTREGADO','CANCELADO')"),
				@CheckConstraint(name = "ck_pedido_montos",
						constraint = "subtotal >= 0 AND descuento >= 0 AND iva >= 0 AND total >= 0"),
				@CheckConstraint(name = "ck_pedido_entrega",
						constraint = "requiere_entrega = FALSE OR (direccion_entrega IS NOT NULL AND id_zona_entrega IS NOT NULL)") })
public class PedidoJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_pedido")
	private Integer idPedido;

	@Generated
	@ColumnDefault("'PED-' || LPAD(nextval('seq_numero_pedido')::TEXT, 6, '0')")
	@Column(name = "numero", length = 12, nullable = false, unique = true, insertable = false, updatable = false)
	private String numero;

	@ManyToOne
	@JoinColumn(name = "id_cliente", nullable = false)
	private ClienteJpa cliente;

	@ManyToOne
	@JoinColumn(name = "id_farmacia", nullable = false)
	private FarmaciaJpa farmacia;

	@ManyToOne
	@JoinColumn(name = "id_vendedor")
	private UsuarioJpa vendedor;

	@Column(name = "canal", length = 10, nullable = false)
	private String canal;

	@ColumnDefault("false")
	@Column(name = "requiere_entrega", nullable = false)
	private Boolean requiereEntrega = false;

	@Column(name = "direccion_entrega", length = 200)
	private String direccionEntrega;

	@ManyToOne
	@JoinColumn(name = "id_zona_entrega")
	private ZonaJpa zonaEntrega;

	@ColumnDefault("'REGISTRADO'")
	@Column(name = "estado", length = 15, nullable = false)
	private String estado = "REGISTRADO";

	@ColumnDefault("0")
	@Column(name = "subtotal", precision = 12, scale = 2, nullable = false)
	private BigDecimal subtotal = BigDecimal.ZERO;

	@ColumnDefault("0")
	@Column(name = "descuento", precision = 12, scale = 2, nullable = false)
	private BigDecimal descuento = BigDecimal.ZERO;

	@ColumnDefault("0")
	@Column(name = "iva", precision = 12, scale = 2, nullable = false)
	private BigDecimal iva = BigDecimal.ZERO;

	@ColumnDefault("0")
	@Column(name = "total", precision = 12, scale = 2, nullable = false)
	private BigDecimal total = BigDecimal.ZERO;

	@ColumnDefault("0")
	@Column(name = "peso_total_kg", precision = 10, scale = 3, nullable = false)
	private BigDecimal pesoTotalKg = BigDecimal.ZERO;

	@CreationTimestamp
	@ColumnDefault("CURRENT_TIMESTAMP")
	@Column(name = "fecha_pedido", nullable = false, updatable = false)
	private LocalDateTime fechaPedido;

	@ManyToOne
	@JoinColumn(name = "id_usuario_ultimo_cambio")
	private UsuarioJpa usuarioUltimoCambio;
}
