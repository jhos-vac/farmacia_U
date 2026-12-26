package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Farmacia;
import com.uisrael.farmacia.dominio.repositorios.IFarmaciaRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.FarmaciaJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.IFarmaciaJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.IFarmaciaJpaRepositorio;

public class FarmaciaRepositorioImpl implements IFarmaciaRepositorio {

	private final IFarmaciaJpaRepositorio jpaRepository;

	private final IFarmaciaJpaMapper entityMapper;

	public FarmaciaRepositorioImpl(IFarmaciaJpaRepositorio jpaRepository, IFarmaciaJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Farmacia guardar(Farmacia farmacia) {
		FarmaciaJpa entity = entityMapper.toEntity(farmacia);
		FarmaciaJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Farmacia> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Farmacia> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
