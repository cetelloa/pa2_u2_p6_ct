package com.uce.edu.ec.infrastructure.repository;

import com.uce.edu.ec.domain.model.Estudiante;
import com.uce.edu.ec.domain.repository.GenericRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteRepositoryImpl extends GenericRepositoryImpl<Estudiante, Integer> 
        implements GenericRepository<Estudiante, Integer> {
    
    public EstudianteRepositoryImpl() {
        super(Estudiante.class);
    }
}
