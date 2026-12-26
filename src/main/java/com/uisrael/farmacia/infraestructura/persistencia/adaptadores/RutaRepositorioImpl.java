package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Ruta;
import com.uisrael.farmacia.dominio.repositorios.IRutaRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.RutaJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.IRutaJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.IRutaJpaRepositorio;

public class RutaRepositorioImpl implements IRutaRepositorio {

	private final IRutaJpaRepositorio jpaRepository;

	private final IRutaJpaMapper entityMapper;

	public RutaRepositorioImpl(IRutaJpaRepositorio jpaRepository, IRutaJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Ruta guardar(Ruta ruta) {
		RutaJpa entity = entityMapper.toEntity(ruta);
		RutaJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Ruta> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Ruta> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
