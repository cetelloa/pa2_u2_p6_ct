package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Estudiante;
import com.uce.edu.ec.domain.repository.GenericRepository;
import com.uce.edu.ec.infrastructure.repository.EstudianteRepositoryImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EstudianteService extends GenericService<Estudiante, Integer> {

    @Inject
    private EstudianteRepositoryImpl estudianteRepository;

    @Override
    protected GenericRepository<Estudiante, Integer> getRepository() {
        return this.estudianteRepository;
    }

}
