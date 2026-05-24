package com.uce.edu.ec.domain.repository;

import java.util.List;

import com.uce.edu.ec.domain.model.Profesor;

public interface ProfesorRepository extends GenericRepository<Profesor, Integer> {

    Profesor seleccionarPorEspecialidad(String especialidad);

    Profesor buscarPorEmail(String email);

    List<Profesor> buscarPorMateria(String materia);

    List<Profesor> buscarPorSalario(double salario);

    List<Profesor> buscarPorIniciales(String iniciales);

}
