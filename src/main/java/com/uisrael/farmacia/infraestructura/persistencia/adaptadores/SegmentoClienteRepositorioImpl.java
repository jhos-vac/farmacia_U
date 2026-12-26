package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.SegmentoCliente;
import com.uisrael.farmacia.dominio.repositorios.ISegmentoClienteRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.SegmentoClienteJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.ISegmentoClienteJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.ISegmentoClienteJpaRepositorio;

public class SegmentoClienteRepositorioImpl implements ISegmentoClienteRepositorio {

	private final ISegmentoClienteJpaRepositorio jpaRepository;

	private final ISegmentoClienteJpaMapper entityMapper;

	public SegmentoClienteRepositorioImpl(ISegmentoClienteJpaRepositorio jpaRepository, ISegmentoClienteJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public SegmentoCliente guardar(SegmentoCliente segmentoCliente) {
		SegmentoClienteJpa entity = entityMapper.toEntity(segmentoCliente);
		SegmentoClienteJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<SegmentoCliente> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<SegmentoCliente> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
