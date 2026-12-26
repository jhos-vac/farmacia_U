package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Transferencia;
import com.uisrael.farmacia.dominio.repositorios.ITransferenciaRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.TransferenciaJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.ITransferenciaJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.ITransferenciaJpaRepositorio;

public class TransferenciaRepositorioImpl implements ITransferenciaRepositorio {

	private final ITransferenciaJpaRepositorio jpaRepository;

	private final ITransferenciaJpaMapper entityMapper;

	public TransferenciaRepositorioImpl(ITransferenciaJpaRepositorio jpaRepository, ITransferenciaJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Transferencia guardar(Transferencia transferencia) {
		TransferenciaJpa entity = entityMapper.toEntity(transferencia);
		TransferenciaJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Transferencia> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Transferencia> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
