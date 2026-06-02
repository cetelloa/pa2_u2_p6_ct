package com.uce.edu.ec.application.service;

import java.time.LocalDate;
import java.util.List;

import com.uce.edu.ec.domain.model.Estudiante;
import com.uce.edu.ec.domain.repository.EstudianteRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EstudianteService { // casos de uso estudiante

    @Inject
    private EstudianteRepository estudianteRepository;

    public void guardar(Estudiante estudiante) {

        this.estudianteRepository.crearEstudiante(estudiante);

    }

    public void actualizar(Estudiante estudiante) {

        this.estudianteRepository.actualizarEstudiante(estudiante);

    }

    public void eliminar(Integer id) {

        this.estudianteRepository.eliminarPorId(id);

    }

    public Estudiante buscar(Integer id) {

        return this.estudianteRepository.seleccionarPorId(id);

    }

    public List<Estudiante> buscarTodos() {

        return this.estudianteRepository.seleccionarTodos();

    }

    public List<Estudiante> buscarPorNombre(String nombre) {

        return this.estudianteRepository.seleccionarPorNombre(nombre);

    }

    public Estudiante seleccionarPorCedula(String cedula) {

        return this.estudianteRepository.seleccionarPorCedula(cedula);

    }

    public List<Estudiante> seleccionarPorGenero(String genero) {

        return this.estudianteRepository.seleccionarPorGenero(genero);

    }

    public List<Estudiante> seleccionarPorGeneroTyped(String genero) {

        return this.estudianteRepository.seleccionarPorGeneroTyped(genero);
    }

    public List<Estudiante> seleccionarPorRangoFecha(LocalDate inicio, LocalDate fin) {

        return this.estudianteRepository.seleccionarPorRangoFecha(inicio, fin);

    }

    public Long contar() {
        return this.estudianteRepository.selccionarContar();
    }

    public List<Estudiante> seleccionarTodosNative() {
        return this.estudianteRepository.seleccionarTodosNative();
    }

    public List<Estudiante> seleccionarTodosCriteria() {
        return this.estudianteRepository.seleccionarTodosCriteria();
    }

    public List<Estudiante> seleccionarPorNombreCriteria(String nombre) {
        return this.estudianteRepository.seleccionarPorNombreCriteria(nombre);
    }

    public List<Estudiante> seleccionarDinamicoCriteria(String nombre, String apellido) {
        return this.estudianteRepository.seleccionarDinamicoCriteria(nombre, apellido);
    }

}
