package com.uce.edu.ec.domain.repository;

import java.time.LocalDate;
import java.util.List;

import com.uce.edu.ec.domain.model.Profesor;

public interface ProfesorRepository extends GenericRepository<Profesor, Integer> {

    Profesor seleccionarPorEspecialidad(String especialidad);

    Profesor buscarPorEmail(String email);

    List<Profesor> buscarPorMateria(String materia);

    List<Profesor> buscarPorSalario(double salario);

    List<Profesor> buscarPorIniciales(String iniciales);

    List<Profesor> seleccionarPorGenero(String genero);

    List<Profesor> seleccionarPorGeneroTyped(String genero);

    List<Profesor> seleccionarPorRangoFecha(LocalDate inicio, LocalDate fin);

    Long seleccionarContar();

    //native

    List<Profesor> seleccionarTodosNative();

    List<Profesor> seleccionarPorRangoSalarioNative(Double salarioMin, Double salarioMax);

    List<Profesor> seleccionarPorNombreLikeNative(String nombre);

    List<Profesor> seleccionarTodosOrdenadoSalarioNative();


    //criteria 

    List<Profesor> seleccionarTodosCriteria();

    List<Profesor> seleccionarPorNombreCriteria(String nombre);

    List<Profesor> seleccionarDinamicoCriteria(String nombre, String apellido);
}
