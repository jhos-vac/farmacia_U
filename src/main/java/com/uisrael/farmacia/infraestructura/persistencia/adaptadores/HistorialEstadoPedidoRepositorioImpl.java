package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.HistorialEstadoPedido;
import com.uisrael.farmacia.dominio.repositorios.IHistorialEstadoPedidoRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.HistorialEstadoPedidoJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.IHistorialEstadoPedidoJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.IHistorialEstadoPedidoJpaRepositorio;

public class HistorialEstadoPedidoRepositorioImpl implements IHistorialEstadoPedidoRepositorio {

	private final IHistorialEstadoPedidoJpaRepositorio jpaRepository;

	private final IHistorialEstadoPedidoJpaMapper entityMapper;

	public HistorialEstadoPedidoRepositorioImpl(IHistorialEstadoPedidoJpaRepositorio jpaRepository, IHistorialEstadoPedidoJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public HistorialEstadoPedido guardar(HistorialEstadoPedido historialEstadoPedido) {
		HistorialEstadoPedidoJpa entity = entityMapper.toEntity(historialEstadoPedido);
		HistorialEstadoPedidoJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<HistorialEstadoPedido> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<HistorialEstadoPedido> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
