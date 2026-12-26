package com.uisrael.farmacia.infraestructura.persistencia.jpa;

import java.io.Serializable;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "repartidor",
		check = @CheckConstraint(name = "ck_repartidor_licencia", constraint = "licencia IN ('A','B','C','D','E')"))
public class RepartidorJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_repartidor")
	private Integer idRepartidor;

	@OneToOne
	@JoinColumn(name = "id_usuario", nullable = false, unique = true)
	private UsuarioJpa usuario;

	@Column(name = "licencia", length = 5, nullable = false)
	private String licencia;

	@ColumnDefault("true")
	@Column(name = "disponible", nullable = false)
	private Boolean disponible = true;
}
