package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Permiso;
import com.uisrael.farmacia.dominio.repositorios.IPermisoRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.PermisoJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.IPermisoJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.IPermisoJpaRepositorio;

public class PermisoRepositorioImpl implements IPermisoRepositorio {

	private final IPermisoJpaRepositorio jpaRepository;

	private final IPermisoJpaMapper entityMapper;

	public PermisoRepositorioImpl(IPermisoJpaRepositorio jpaRepository, IPermisoJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Permiso guardar(Permiso permiso) {
		PermisoJpa entity = entityMapper.toEntity(permiso);
		PermisoJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Permiso> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Permiso> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
