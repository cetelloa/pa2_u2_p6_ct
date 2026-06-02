package com.uce.edu.ec.domain.repository;

import java.time.LocalDate;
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

    List<Estudiante> seleccionarPorGenero(String genero);

    List<Estudiante> seleccionarPorGeneroTyped(String genero);

    List<Estudiante> seleccionarPorRangoFecha(LocalDate inicio, LocalDate fin);

    Long selccionarContar();
    //native
    List<Estudiante> seleccionarTodosNative();

    //criteria
    List<Estudiante> seleccionarTodosCriteria();

    List<Estudiante> seleccionarPorNombreCriteria(String nombre);


    List<Estudiante> seleccionarDinamicoCriteria(String nombre, String apellido);


}