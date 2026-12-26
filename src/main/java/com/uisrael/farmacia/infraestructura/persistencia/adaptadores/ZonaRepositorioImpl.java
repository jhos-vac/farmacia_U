package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Zona;
import com.uisrael.farmacia.dominio.repositorios.IZonaRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.ZonaJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.IZonaJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.IZonaJpaRepositorio;

public class ZonaRepositorioImpl implements IZonaRepositorio {

	private final IZonaJpaRepositorio jpaRepository;

	private final IZonaJpaMapper entityMapper;

	public ZonaRepositorioImpl(IZonaJpaRepositorio jpaRepository, IZonaJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Zona guardar(Zona zona) {
		ZonaJpa entity = entityMapper.toEntity(zona);
		ZonaJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Zona> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Zona> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
