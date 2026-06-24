package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Cuenta;
import com.uce.edu.ec.domain.model.Transferencia;
import com.uce.edu.ec.domain.repository.CuentaRepository;
import com.uce.edu.ec.domain.repository.TransferenciaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class TranferenciaService {
    @Inject
    private TransferenciaRepository transferenciaRepository;
    @Inject
    private CuentaRepository cuentaRepository;

    public void insertarTransferencia(String numeroCuentaOrigen, String numeroCuentaDestino, Double monto) {

    
        Cuenta cuentaOrigen = this.cuentaRepository.buscarCuentaPorNumero(numeroCuentaOrigen);
        Cuenta cuentaDestino = this.cuentaRepository.buscarCuentaPorNumero(numeroCuentaDestino);

        if(cuentaOrigen == null || cuentaDestino == null){
            throw new IllegalArgumentException("Una de las cuentas no existe");
        }
        
        if(numeroCuentaOrigen.equals(numeroCuentaDestino)){
            throw new IllegalArgumentException("No se puede transferir a la misma cuenta"); 
        }

        if(cuentaOrigen.getSaldo() < monto){
            throw new IllegalArgumentException("Saldo insuficiente en la cuenta de origen");
        }

        if(monto <= 0){
            throw new IllegalArgumentException("El monto de la transferencia debe ser mayor a cero");
        }

        cuentaOrigen.setSaldo(cuentaOrigen.getSaldo() - monto);

        cuentaDestino.setSaldo(cuentaDestino.getSaldo()+ monto);

        Transferencia transferencia = new Transferencia();
        transferencia.setCuentaOrigen(cuentaOrigen);
        transferencia.setCuentaDestino(cuentaDestino);
        transferencia.setMonto(monto);

        this.cuentaRepository.actualizarCuenta(cuentaDestino);
        this.cuentaRepository.actualizarCuenta(cuentaOrigen);

        this.transferenciaRepository.insertarTransferencia(transferencia);
        
    }

    public void actualizarTransferencia(Transferencia transferencia) {
        this.transferenciaRepository.actualizarTransferencia(transferencia);
    }

    public Transferencia buscarTransferencia(Integer id) {
        return this.transferenciaRepository.buscarTransferencia(id);
    }

}
