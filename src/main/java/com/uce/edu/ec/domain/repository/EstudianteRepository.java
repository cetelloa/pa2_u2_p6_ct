package com.uce.edu.ec.domain.repository;

import com.uce.edu.ec.domain.model.Estudiante;

public interface EstudianteRepository {

    void crearEstudiante(Estudiante estudiante);
    public Estudiante seleccionarPorId(Integer id);

    void actualizarEstudiante(Estudiante estudiante);
    public void eliminarPorId(Integer id);
}
