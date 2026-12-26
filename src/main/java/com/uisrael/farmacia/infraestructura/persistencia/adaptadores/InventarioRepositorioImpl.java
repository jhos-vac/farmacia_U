package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Inventario;
import com.uisrael.farmacia.dominio.repositorios.IInventarioRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.InventarioJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.IInventarioJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.IInventarioJpaRepositorio;

public class InventarioRepositorioImpl implements IInventarioRepositorio {

	private final IInventarioJpaRepositorio jpaRepository;

	private final IInventarioJpaMapper entityMapper;

	public InventarioRepositorioImpl(IInventarioJpaRepositorio jpaRepository, IInventarioJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Inventario guardar(Inventario inventario) {
		InventarioJpa entity = entityMapper.toEntity(inventario);
		InventarioJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Inventario> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Inventario> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
