package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Empleado;
import com.uce.edu.ec.domain.repository.EmpleadoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped

public class EmpleadoService {

    @Inject
    private EmpleadoRepository empleadoRepository;

    @Inject
    private CiudadanoService ciudadanoService;

    @Transactional
    public void crearEmpleado(Empleado empleado) {

        // Ciudadano ciudadano = new Ciudadano();
        // ciudadano.setFechaNacimiento(LocalDateTime.now().minusYears(30));
        // ciudadano.setNombre("Jenifer Obando");
        // this.ciudadanoService.crearCiudadano(ciudadano);

        // ciudadano.setNombre("Cambio");

        // empleado.setCiudadano(ciudadano);

        this.empleadoRepository.crearEmpleado(empleado);
    }

}
