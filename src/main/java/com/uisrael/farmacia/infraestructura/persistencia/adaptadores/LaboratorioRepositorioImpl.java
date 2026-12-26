package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Laboratorio;
import com.uisrael.farmacia.dominio.repositorios.ILaboratorioRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.LaboratorioJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.ILaboratorioJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.ILaboratorioJpaRepositorio;

public class LaboratorioRepositorioImpl implements ILaboratorioRepositorio {

	private final ILaboratorioJpaRepositorio jpaRepository;

	private final ILaboratorioJpaMapper entityMapper;

	public LaboratorioRepositorioImpl(ILaboratorioJpaRepositorio jpaRepository, ILaboratorioJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Laboratorio guardar(Laboratorio laboratorio) {
		LaboratorioJpa entity = entityMapper.toEntity(laboratorio);
		LaboratorioJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Laboratorio> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Laboratorio> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
