package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Vehiculo;
import com.uisrael.farmacia.dominio.repositorios.IVehiculoRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.VehiculoJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.IVehiculoJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.IVehiculoJpaRepositorio;

public class VehiculoRepositorioImpl implements IVehiculoRepositorio {

	private final IVehiculoJpaRepositorio jpaRepository;

	private final IVehiculoJpaMapper entityMapper;

	public VehiculoRepositorioImpl(IVehiculoJpaRepositorio jpaRepository, IVehiculoJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Vehiculo guardar(Vehiculo vehiculo) {
		VehiculoJpa entity = entityMapper.toEntity(vehiculo);
		VehiculoJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Vehiculo> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Vehiculo> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
