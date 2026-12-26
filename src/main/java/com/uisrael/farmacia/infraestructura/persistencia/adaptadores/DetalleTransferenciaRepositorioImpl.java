package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.DetalleTransferencia;
import com.uisrael.farmacia.dominio.repositorios.IDetalleTransferenciaRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.DetalleTransferenciaJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.IDetalleTransferenciaJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.IDetalleTransferenciaJpaRepositorio;

public class DetalleTransferenciaRepositorioImpl implements IDetalleTransferenciaRepositorio {

	private final IDetalleTransferenciaJpaRepositorio jpaRepository;

	private final IDetalleTransferenciaJpaMapper entityMapper;

	public DetalleTransferenciaRepositorioImpl(IDetalleTransferenciaJpaRepositorio jpaRepository, IDetalleTransferenciaJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public DetalleTransferencia guardar(DetalleTransferencia detalleTransferencia) {
		DetalleTransferenciaJpa entity = entityMapper.toEntity(detalleTransferencia);
		DetalleTransferenciaJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<DetalleTransferencia> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<DetalleTransferencia> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
