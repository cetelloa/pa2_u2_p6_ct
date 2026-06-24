package com.uce.edu.ec.domain.repository;

import com.uce.edu.ec.domain.model.Cuenta;

public interface CuentaRepository {

    void insertarCuenta(Cuenta cuenta);

    void actualizarCuenta(Cuenta cuenta);

    Cuenta buscarCuentaPorNumero(String numeroCuenta);
}
