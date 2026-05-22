package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Profesor;
import com.uce.edu.ec.domain.repository.ProfesorRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfesorService {

    @Inject
    private ProfesorRepository profesorRepository;

    public void guardar(Profesor profesor) {
        this.profesorRepository.crearProfesor(profesor);
    }

    public void actualizar(Profesor profesor) {
        this.profesorRepository.actualizarProfesor(profesor);
    }

    public void eliminar(Integer id) {
        this.profesorRepository.eliminarPorId(id);
    }

    public Profesor buscar(Integer id) {
        return this.profesorRepository.seleccionarPorId(id);
    }

}
