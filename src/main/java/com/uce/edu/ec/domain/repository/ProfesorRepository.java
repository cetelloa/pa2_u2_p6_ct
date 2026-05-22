package com.uce.edu.ec.domain.repository;

import com.uce.edu.ec.domain.model.Profesor;

public interface ProfesorRepository {

    void crearProfesor(Profesor profesor);
    Profesor seleccionarPorId(Integer id);
    void actualizarProfesor(Profesor profesor);
    void eliminarPorId(Integer id);

}
