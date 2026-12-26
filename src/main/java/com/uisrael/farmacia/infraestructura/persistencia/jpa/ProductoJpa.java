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
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "producto",
		indexes = {
				@Index(name = "ix_producto_categoria", columnList = "id_categoria"),
				@Index(name = "ix_producto_laboratorio", columnList = "id_laboratorio") },
		check = {
				@CheckConstraint(name = "ck_producto_tipo",
						constraint = "tipo IN ('MEDICAMENTO','CUIDADO_PERSONAL','ARTICULO_MEDICO')"),
				@CheckConstraint(name = "ck_producto_precio", constraint = "precio_venta > 0"),
				@CheckConstraint(name = "ck_producto_peso", constraint = "peso_kg >= 0"),
				@CheckConstraint(name = "ck_producto_minimo", constraint = "stock_minimo >= 0") })
public class ProductoJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_producto")
	private Integer idProducto;

	@Column(name = "codigo", length = 20, nullable = false, unique = true)
	private String codigo;

	@Column(name = "nombre", length = 120, nullable = false)
	private String nombre;

	@Column(name = "descripcion", length = 300)
	private String descripcion;

	@Column(name = "tipo", length = 20, nullable = false)
	private String tipo;

	@ManyToOne
	@JoinColumn(name = "id_categoria", nullable = false)
	private CategoriaJpa categoria;

	@ManyToOne
	@JoinColumn(name = "id_laboratorio", nullable = false)
	private LaboratorioJpa laboratorio;

	@Column(name = "precio_venta", precision = 10, scale = 2, nullable = false)
	private BigDecimal precioVenta;

	@ColumnDefault("false")
	@Column(name = "graba_iva", nullable = false)
	private Boolean grabaIva = false;

	@ColumnDefault("false")
	@Column(name = "requiere_receta", nullable = false)
	private Boolean requiereReceta = false;

	@ColumnDefault("0.100")
	@Column(name = "peso_kg", precision = 8, scale = 3, nullable = false)
	private BigDecimal pesoKg = new BigDecimal("0.100");

	@ColumnDefault("10")
	@Column(name = "stock_minimo", nullable = false)
	private Integer stockMinimo = 10;

	@ColumnDefault("true")
	@Column(name = "activo", nullable = false)
	private Boolean activo = true;
}
