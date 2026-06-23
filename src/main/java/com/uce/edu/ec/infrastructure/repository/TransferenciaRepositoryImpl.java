package com.uce.edu.ec.infrastructure.repository;

import com.uce.edu.ec.domain.model.Transferencia;
import com.uce.edu.ec.domain.repository.TransferenciaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaRepositoryImpl implements TransferenciaRepository {

    @Inject
    private EntityManager em;

    @Override
    public void insertarTransferencia(Transferencia transferencia) {
        this.em.persist(transferencia);
    }

    @Override
    public void actualizarTransferencia(Transferencia transferencia) {
        this.em.merge(transferencia);
    }

    @Override
    public Transferencia buscarTransferencia(Integer id) {
        return this.em.find(Transferencia.class, id);
    }

}
