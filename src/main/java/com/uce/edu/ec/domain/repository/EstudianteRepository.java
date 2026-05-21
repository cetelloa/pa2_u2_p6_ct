package com.uce.edu.ec.domain.repository;

import com.uce.edu.ec.domain.model.Estudiante;

public interface EstudianteRepository {

    void crearEstudiante(Estudiante estudiante);
    Estudiante seleccionarPorId(Integer id);
    void actualizarEstudiante(Estudiante estudiante);
    void eliminarPorId(Integer id);

}