package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Cliente;
import com.uce.edu.ec.domain.repository.ClienteRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ClienteService {
    @Inject
    private ClienteRepository clienteRepository;

    public void guardarCliente(Cliente cliente) {
        this.clienteRepository.guardar(cliente);
    }
}
