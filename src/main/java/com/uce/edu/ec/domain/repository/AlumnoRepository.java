package com.uce.edu.ec.domain.repository;

import com.uce.edu.ec.domain.model.Alumno;

public interface AlumnoRepository {

    void crearAlumno(Alumno alumno);

    Alumno buscarAlumnoPorId(Integer id);

}
