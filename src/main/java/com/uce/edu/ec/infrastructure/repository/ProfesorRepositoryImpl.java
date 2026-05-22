package com.uce.edu.ec.infrastructure.repository;

import com.uce.edu.ec.domain.model.Profesor;
import com.uce.edu.ec.domain.repository.ProfesorRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProfesorRepositoryImpl implements ProfesorRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crearProfesor(Profesor profesor) {
        this.em.persist(profesor);
    }

    @Override
    public Profesor seleccionarPorId(Integer id) {
        return this.em.find(Profesor.class, id);
    }

    @Override
    public void actualizarProfesor(Profesor profesor) {
        this.em.merge(profesor);
    }

    @Override
    public void eliminarPorId(Integer id) {
        this.em.remove(this.seleccionarPorId(id));
    }

}
