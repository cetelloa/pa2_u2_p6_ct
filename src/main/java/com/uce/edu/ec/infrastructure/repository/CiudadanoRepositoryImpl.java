package com.uce.edu.ec.infrastructure.repository;

import com.uce.edu.ec.domain.model.Ciudadano;
import com.uce.edu.ec.domain.repository.CiudadanoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CiudadanoRepositoryImpl implements CiudadanoRepository {


    @Inject
    private EntityManager entityManager;

    @Override
    public void crearCiudadano(Ciudadano ciudadano) {
        this.entityManager.persist(ciudadano);
      
    }

}
