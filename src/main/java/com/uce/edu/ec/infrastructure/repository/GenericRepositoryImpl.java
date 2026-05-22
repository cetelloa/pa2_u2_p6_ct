package com.uce.edu.ec.infrastructure.repository;

import com.uce.edu.ec.domain.repository.GenericRepository;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Transactional
public abstract class GenericRepositoryImpl<T, ID> implements GenericRepository<T, ID> {

    @Inject
    private EntityManager em;

    protected abstract Class<T> getEntityClass();

    @Override
    public void crear(T entity) {
        this.em.persist(entity);
    }

    @Override
    public T seleccionarPorId(ID id) {
        return this.em.find(getEntityClass(), id);
    }

    @Override
    public void actualizar(T entity) {
        this.em.merge(entity);
    }

    @Override
    public void eliminarPorId(ID id) {
        T entity = this.em.find(getEntityClass(), id);
        if (entity != null) {
            this.em.remove(entity);
        }
    }

}
