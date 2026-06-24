package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Cuenta;
import com.uce.edu.ec.domain.repository.CuentaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CuentaService {

    @Inject
    private CuentaRepository cuentaRepository;

    public void insertarCuenta(Cuenta cuenta) {
        this.cuentaRepository.insertarCuenta(cuenta);
    }

    public void actualizarCuenta(Cuenta cuenta) {
        this.cuentaRepository.actualizarCuenta(cuenta);
    }

    public Cuenta buscarCuentaPorNumero(String numeroCuenta) {
        return this.cuentaRepository.buscarCuentaPorNumero(numeroCuenta);
    }

}
