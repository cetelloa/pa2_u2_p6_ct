package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Profesor;
import com.uce.edu.ec.domain.repository.GenericRepository;
import com.uce.edu.ec.infrastructure.repository.ProfesorRepositoryImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfesorService extends GenericService<Profesor, Integer> {

    @Inject
    private ProfesorRepositoryImpl profesorRepository;

    @Override
    protected GenericRepository<Profesor, Integer> getRepository() {
        return this.profesorRepository;
    }

}
