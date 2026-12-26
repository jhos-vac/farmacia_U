package com.uisrael.farmacia.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmacia.dominio.entidades.Cliente;
import com.uisrael.farmacia.dominio.repositorios.IClienteRepositorio;
import com.uisrael.farmacia.infraestructura.persistencia.jpa.ClienteJpa;
import com.uisrael.farmacia.infraestructura.persistencia.mapeadores.IClienteJpaMapper;
import com.uisrael.farmacia.infraestructura.persistencia.repositorios.IClienteJpaRepositorio;

public class ClienteRepositorioImpl implements IClienteRepositorio {

	private final IClienteJpaRepositorio jpaRepository;

	private final IClienteJpaMapper entityMapper;

	public ClienteRepositorioImpl(IClienteJpaRepositorio jpaRepository, IClienteJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Cliente guardar(Cliente cliente) {
		ClienteJpa entity = entityMapper.toEntity(cliente);
		ClienteJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Cliente> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Cliente> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
