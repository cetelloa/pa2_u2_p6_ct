package com.uce.edu.ec.infrastructure.repository;

import com.uce.edu.ec.domain.model.Profesor;
import com.uce.edu.ec.domain.repository.GenericRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProfesorRepositoryImpl extends GenericRepositoryImpl<Profesor, Integer> implements GenericRepository<Profesor, Integer>{
    public ProfesorRepositoryImpl() {
        super(Profesor.class);
    }

}
