package com.uce.edu.ec.domain.repository;

import com.uce.edu.ec.domain.model.Transferencia;

public interface TransferenciaRepository {

    void insertarTransferencia(Transferencia transferencia);

    void actualizarTransferencia(Transferencia transferencia);

    Transferencia buscarTransferencia(Integer id);
}
