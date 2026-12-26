package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.MovimientoInventario;
import com.uisrael.farmacia.dominio.repositorios.IMovimientoInventarioRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.MovimientoInventarioJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.IMovimientoInventarioJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.IMovimientoInventarioJpaRepositorio;

public class MovimientoInventarioRepositorioImpl implements IMovimientoInventarioRepositorio {

	private final IMovimientoInventarioJpaRepositorio jpaRepository;

	private final IMovimientoInventarioJpaMapper entityMapper;

	public MovimientoInventarioRepositorioImpl(IMovimientoInventarioJpaRepositorio jpaRepository, IMovimientoInventarioJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public MovimientoInventario guardar(MovimientoInventario movimientoInventario) {
		MovimientoInventarioJpa entity = entityMapper.toEntity(movimientoInventario);
		MovimientoInventarioJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<MovimientoInventario> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<MovimientoInventario> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
