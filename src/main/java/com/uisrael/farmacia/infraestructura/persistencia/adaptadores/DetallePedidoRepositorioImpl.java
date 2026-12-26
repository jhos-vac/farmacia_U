package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.DetallePedido;
import com.uisrael.farmacia.dominio.repositorios.IDetallePedidoRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.DetallePedidoJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.IDetallePedidoJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.IDetallePedidoJpaRepositorio;

public class DetallePedidoRepositorioImpl implements IDetallePedidoRepositorio {

	private final IDetallePedidoJpaRepositorio jpaRepository;

	private final IDetallePedidoJpaMapper entityMapper;

	public DetallePedidoRepositorioImpl(IDetallePedidoJpaRepositorio jpaRepository, IDetallePedidoJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public DetallePedido guardar(DetallePedido detallePedido) {
		DetallePedidoJpa entity = entityMapper.toEntity(detallePedido);
		DetallePedidoJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<DetallePedido> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<DetallePedido> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
