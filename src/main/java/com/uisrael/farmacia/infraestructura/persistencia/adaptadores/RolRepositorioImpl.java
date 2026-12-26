package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Rol;
import com.uisrael.farmacia.dominio.repositorios.IRolRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.RolJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.IRolJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.IRolJpaRepositorio;

public class RolRepositorioImpl implements IRolRepositorio {

	private final IRolJpaRepositorio jpaRepository;

	private final IRolJpaMapper entityMapper;

	public RolRepositorioImpl(IRolJpaRepositorio jpaRepository, IRolJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Rol guardar(Rol rol) {
		RolJpa entity = entityMapper.toEntity(rol);
		RolJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Rol> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Rol> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
