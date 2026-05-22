package com.uce.edu.ec.infrastructure.repository;

import com.uce.edu.ec.domain.model.Estudiante;
import com.uce.edu.ec.domain.repository.EstudianteRepository;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EstudianteRepositoryImpl extends GenericRepositoryImpl<Estudiante, Integer>
        implements EstudianteRepository {

    @Override
    protected Class<Estudiante> getEntityClass() {
        return Estudiante.class;
    }

}
