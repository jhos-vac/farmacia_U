package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Repartidor;
import com.uisrael.farmacia.dominio.repositorios.IRepartidorRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.RepartidorJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.IRepartidorJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.IRepartidorJpaRepositorio;

public class RepartidorRepositorioImpl implements IRepartidorRepositorio {

	private final IRepartidorJpaRepositorio jpaRepository;

	private final IRepartidorJpaMapper entityMapper;

	public RepartidorRepositorioImpl(IRepartidorJpaRepositorio jpaRepository, IRepartidorJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Repartidor guardar(Repartidor repartidor) {
		RepartidorJpa entity = entityMapper.toEntity(repartidor);
		RepartidorJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Repartidor> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Repartidor> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
