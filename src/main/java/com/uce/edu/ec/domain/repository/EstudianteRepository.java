package com.uce.edu.ec.domain.repository;

import java.util.List;

import com.uce.edu.ec.domain.model.Estudiante;

public interface EstudianteRepository extends GenericRepository<Estudiante, Integer> {

    List<Estudiante> seleccionarPorNombre(String nombre);

    Estudiante seleccionarPorCedula(String cedula);


}