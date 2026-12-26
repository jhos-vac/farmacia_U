package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Pedido;
import com.uisrael.farmacia.dominio.repositorios.IPedidoRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.PedidoJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.IPedidoJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.IPedidoJpaRepositorio;

public class PedidoRepositorioImpl implements IPedidoRepositorio {

	private final IPedidoJpaRepositorio jpaRepository;

	private final IPedidoJpaMapper entityMapper;

	public PedidoRepositorioImpl(IPedidoJpaRepositorio jpaRepository, IPedidoJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Pedido guardar(Pedido pedido) {
		PedidoJpa entity = entityMapper.toEntity(pedido);
		PedidoJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Pedido> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Pedido> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
