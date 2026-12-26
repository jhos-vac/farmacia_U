package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.RutaEntrega;
import com.uisrael.farmacia.dominio.repositorios.IRutaEntregaRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.RutaEntregaJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.IRutaEntregaJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.IRutaEntregaJpaRepositorio;

public class RutaEntregaRepositorioImpl implements IRutaEntregaRepositorio {

	private final IRutaEntregaJpaRepositorio jpaRepository;

	private final IRutaEntregaJpaMapper entityMapper;

	public RutaEntregaRepositorioImpl(IRutaEntregaJpaRepositorio jpaRepository, IRutaEntregaJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public RutaEntrega guardar(RutaEntrega rutaEntrega) {
		RutaEntregaJpa entity = entityMapper.toEntity(rutaEntrega);
		RutaEntregaJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<RutaEntrega> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<RutaEntrega> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
