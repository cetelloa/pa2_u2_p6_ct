package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Profesor;
import com.uce.edu.ec.domain.repository.GenericRepository;
import com.uce.edu.ec.domain.repository.ProfesorRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfesorService extends GenericService<Profesor, Integer> {

    @Inject
    private ProfesorRepository profesorRepository;

    @Override
    protected GenericRepository<Profesor, Integer> getRepository() {
        return profesorRepository;
    }

}
