package com.uce.edu.ec.infrastructure.repository;

import com.uce.edu.ec.domain.model.Profesor;
import com.uce.edu.ec.domain.repository.ProfesorRepository;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProfesorRepositoryImpl extends GenericRepositoryImpl<Profesor, Integer>
        implements ProfesorRepository {

    @Override
    protected Class<Profesor> getEntityClass() {
        return Profesor.class;
    }

}
