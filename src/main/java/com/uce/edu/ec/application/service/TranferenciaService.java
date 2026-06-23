package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Transferencia;
import com.uce.edu.ec.domain.repository.TransferenciaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class TranferenciaService {
    @Inject
    private TransferenciaRepository transferenciaRepository;

    public void insertarTransferencia(Transferencia transferencia) {
        this.transferenciaRepository.insertarTransferencia(transferencia);
    }

    public void actualizarTransferencia(Transferencia transferencia) {
        this.transferenciaRepository.actualizarTransferencia(transferencia);
    }

    public Transferencia buscarTransferencia(Integer id) {
        return this.transferenciaRepository.buscarTransferencia(id);
    }

}
