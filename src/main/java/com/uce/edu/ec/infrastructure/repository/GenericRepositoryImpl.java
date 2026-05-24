package com.uce.edu.ec.infrastructure.repository;

import java.util.List;

import com.uce.edu.ec.domain.repository.GenericRepository;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Transactional
public abstract class GenericRepositoryImpl <T, ID> implements GenericRepository<T, ID> {

    @Inject
    private EntityManager em;

    protected abstract Class<T> getEntityClass();
    protected abstract String getEntityName();

    @Override
    public void crear(T entidad) {
        this.em.persist(entidad);
    }
    @Override
    public T seleccionarPorId(ID id) {
        return this.em.find(getEntityClass(), id);
    }
    @Override
    public void actualizar(T entidad) {
        this.em.merge(entidad);
    }
    @Override
    public void eliminarPorId(ID id) {
        this.em.remove(this.seleccionarPorId(id));
    }
    @Override
    public List<T> seleccionarTodos() {
        TypedQuery<T> query = this.em.createQuery(
            "SELECT e FROM " + getEntityName() + " e", getEntityClass()
        );
        return query.getResultList();
    }

}
