package com.uce.edu.ec.domain.repository;

import java.util.List;

import com.uce.edu.ec.domain.model.Estudiante;

public interface EstudianteRepository {

    void crearEstudiante(Estudiante estudiante);

    Estudiante seleccionarPorId(Integer id);

    void actualizarEstudiante(Estudiante estudiante);

    void eliminarPorId(Integer id);

    List<Estudiante> seleccionarTodos();

    List<Estudiante> seleccionarPorNombre(String nombre);

    Estudiante seleccionarPorCedula(String cedula);

}