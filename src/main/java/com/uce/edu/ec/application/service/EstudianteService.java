package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Estudiante;
import com.uce.edu.ec.domain.repository.EstudianteRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EstudianteService { //casos de uso estudiante

    @Inject
    private EstudianteRepository estudianteRepository;

    public void guardar(Estudiante estudiante){

        this.estudianteRepository.crearEstudiante(estudiante);

    }

    public void actualizar(Estudiante estudiante){

        this.estudianteRepository.actualizarEstudiante(estudiante);

    }

    public void eliminar(Integer id){

        this.estudianteRepository.eliminarPorId(id);

    }

    public Estudiante buscar(Integer id){

      return this.estudianteRepository.seleccionarPorId(id);

    }



}
