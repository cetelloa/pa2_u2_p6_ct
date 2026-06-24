package com.uce.edu.ec.infrastructure.repository;

import com.uce.edu.ec.domain.model.Cuenta;
import com.uce.edu.ec.domain.repository.CuentaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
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

    @Override
    public Cuenta buscarCuentaPorNumero(String numeroCuenta) {

        TypedQuery<Cuenta> query = this.em.createQuery("SELECT c FROM Cuenta c WHERE c.numeroCuenta = :numeroCuenta",
                Cuenta.class);
        query.setParameter("numeroCuenta", numeroCuenta);
        return query.getSingleResult();
    }

    @Override
    public void actualizarCuenta(Cuenta cuenta) {
        this.em.merge(cuenta);
    }

}
