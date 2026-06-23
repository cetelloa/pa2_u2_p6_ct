package com.uce.edu.ec.infrastructure.repository;

import com.uce.edu.ec.domain.model.Cuenta;
import com.uce.edu.ec.domain.repository.CuentaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CuentaRepositoryImpl implements CuentaRepository {

    @Inject
    private EntityManager em;

    @Override
    public void insertarCuenta(Cuenta cuenta) {

        this.em.persist(cuenta);
    }

}
