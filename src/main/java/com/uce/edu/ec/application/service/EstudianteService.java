package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Estudiante;
import com.uce.edu.ec.domain.repository.EstudianteRepository;
import com.uce.edu.ec.domain.repository.GenericRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EstudianteService extends GenericService<Estudiante, Integer> { //casos de uso estudiante

    @Inject
    private EstudianteRepository estudianteRepository;

    @Override
    protected GenericRepository<Estudiante, Integer> getRepository() {
        return estudianteRepository;
    }

}
