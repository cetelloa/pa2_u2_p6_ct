package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Alumno;
import com.uce.edu.ec.domain.repository.AlumnoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class AlumnoService {

    @Inject
    private AlumnoRepository alumnoRepository;

    public void crearAlumno(Alumno alumno) {
        this.alumnoRepository.crearAlumno(alumno);
    }

    public Alumno buscarAlumnoPorId(Integer id) {
        return this.alumnoRepository.buscarAlumnoPorId(id);
    }

}
