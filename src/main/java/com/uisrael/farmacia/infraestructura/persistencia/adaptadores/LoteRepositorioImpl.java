package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Lote;
import com.uisrael.farmacia.dominio.repositorios.ILoteRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.LoteJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.ILoteJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.ILoteJpaRepositorio;

public class LoteRepositorioImpl implements ILoteRepositorio {

	private final ILoteJpaRepositorio jpaRepository;

	private final ILoteJpaMapper entityMapper;

	public LoteRepositorioImpl(ILoteJpaRepositorio jpaRepository, ILoteJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Lote guardar(Lote lote) {
		LoteJpa entity = entityMapper.toEntity(lote);
		LoteJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Lote> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Lote> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
