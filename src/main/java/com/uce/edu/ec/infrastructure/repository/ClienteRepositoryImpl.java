package com.uce.edu.ec.infrastructure.repository;

import com.uce.edu.ec.domain.model.Cliente;
import com.uce.edu.ec.domain.repository.ClienteRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    private EntityManager em;

    @Override
    public void guardar(Cliente cliente) {
        this.em.persist(cliente);

    }

}
