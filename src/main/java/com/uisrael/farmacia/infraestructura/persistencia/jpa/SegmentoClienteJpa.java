package com.uisrael.farmacia.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "segmento_cliente",
		check = @CheckConstraint(name = "ck_segmento_valores",
				constraint = "compras_minimas >= 0 AND monto_minimo >= 0 AND descuento_pct BETWEEN 0 AND 100"))
public class SegmentoClienteJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_segmento")
	private Integer idSegmento;

	@Column(name = "nombre", length = 30, nullable = false, unique = true)
	private String nombre;

	@Column(name = "compras_minimas", nullable = false)
	private Integer comprasMinimas;

	@Column(name = "monto_minimo", precision = 12, scale = 2, nullable = false)
	private BigDecimal montoMinimo;

	@ColumnDefault("0")
	@Column(name = "descuento_pct", precision = 5, scale = 2, nullable = false)
	private BigDecimal descuentoPct = BigDecimal.ZERO;

	@Column(name = "descripcion", length = 200)
	private String descripcion;
}
