package com.uce.edu.ec.infrastructure.repository;

import org.glassfish.jaxb.core.v2.model.core.ID;

import com.uce.edu.ec.domain.repository.GenericRepository;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

public abstract class GenericRepositoryImpl<T, ID> implements GenericRepository<T, ID> {

    // Principal gestor que gestiona e implementa url (CRUD) de la base de datos
    @Inject
    private EntityManager em;

    private Class<T> entityClass;

    public GenericRepositoryImpl(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    /////////////////////CRUD GENERICO/////////////////////
    @Override
    public void crear(T entity) {
        this.em.persist(entity);
    }

    @Override
    public T seleccionarPorId(ID id) {
        return this.em.find(entityClass, id);
    }

    @Override
    public void actualizar(T entity) {
        this.em.merge(entity);
    }

    @Override
    public void eliminarPorId(ID id) {
        T entity = this.seleccionarPorId(id);
        if (entity != null) {
            this.em.remove(entity);
        }
    }

}
