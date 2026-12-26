package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Compra;
import com.uisrael.farmacia.dominio.repositorios.ICompraRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.CompraJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.ICompraJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.ICompraJpaRepositorio;

public class CompraRepositorioImpl implements ICompraRepositorio {

	private final ICompraJpaRepositorio jpaRepository;

	private final ICompraJpaMapper entityMapper;

	public CompraRepositorioImpl(ICompraJpaRepositorio jpaRepository, ICompraJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Compra guardar(Compra compra) {
		CompraJpa entity = entityMapper.toEntity(compra);
		CompraJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Compra> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Compra> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
