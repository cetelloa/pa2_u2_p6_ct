package com.uce.edu.ec.infrastructure.repository;

import com.uce.edu.ec.domain.model.Alumno;
import com.uce.edu.ec.domain.repository.AlumnoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AlumnoRepositoryImpl implements AlumnoRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crearAlumno(Alumno alumno) {

        this.em.persist(alumno);

    }

    @Override
    public Alumno buscarAlumnoPorId(Integer id) {
        return this.em.find(Alumno.class, id);
    }

}
