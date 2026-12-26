package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.DetalleCompra;
import com.uisrael.farmacia.dominio.repositorios.IDetalleCompraRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.DetalleCompraJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.IDetalleCompraJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.IDetalleCompraJpaRepositorio;

public class DetalleCompraRepositorioImpl implements IDetalleCompraRepositorio {

	private final IDetalleCompraJpaRepositorio jpaRepository;

	private final IDetalleCompraJpaMapper entityMapper;

	public DetalleCompraRepositorioImpl(IDetalleCompraJpaRepositorio jpaRepository, IDetalleCompraJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public DetalleCompra guardar(DetalleCompra detalleCompra) {
		DetalleCompraJpa entity = entityMapper.toEntity(detalleCompra);
		DetalleCompraJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<DetalleCompra> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<DetalleCompra> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
