package com.uce.edu.ec.application.service;

import java.util.List;

import com.uce.edu.ec.domain.model.Estudiante;
import com.uce.edu.ec.domain.model.Profesor;
import com.uce.edu.ec.domain.repository.GenericRepository;
import com.uce.edu.ec.domain.repository.ProfesorRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfesorService extends GenericService<Profesor, Integer> {

    @Inject
    private ProfesorRepository profesorRepository;

    @Override
    protected GenericRepository<Profesor, Integer> getRepository() {
        return profesorRepository;
    }

    public Profesor seleccionarPorEspecialidad(String especialidad) {
        return this.profesorRepository.seleccionarPorEspecialidad(especialidad);
    }

    public Profesor buscarPorEmail(String email) {
        return this.profesorRepository.buscarPorEmail(email);
    }

    public java.util.List<Profesor> buscarPorMateria(String materia) {
        return this.profesorRepository.buscarPorMateria(materia);
    }

    public List<Profesor> buscarPorSalario(double salario) {
        return this.profesorRepository.buscarPorSalario(salario);
    }

    public List<Profesor> buscarPorIniciales(String iniciales) {
        return this.profesorRepository.buscarPorIniciales(iniciales);
    }

    public List<Profesor> seleccionarPorGenero(String genero) {
        return this.profesorRepository.seleccionarPorGenero(genero);
    }

    public List<Profesor> seleccionarPorGeneroTyped(String genero) {
        return this.profesorRepository.seleccionarPorGeneroTyped(genero);
    }

    public List<Profesor> seleccionarPorRangoFecha(java.time.LocalDate inicio, java.time.LocalDate fin) {
        return this.profesorRepository.seleccionarPorRangoFecha(inicio, fin);
    }

    public Long seleccionarContar() {
        return this.profesorRepository.seleccionarContar();
    }

    //native queries

    public List<Profesor> seleccionarTodosNative() {
        return this.profesorRepository.seleccionarTodosNative();
    }

    public List<Profesor> seleccionarPorRangoSalarioNative(Double salarioMin, Double salarioMax) {
        return this.profesorRepository.seleccionarPorRangoSalarioNative(salarioMin, salarioMax);
    }

    public List<Profesor> seleccionarPorNombreLikeNative(String nombre) {
        return this.profesorRepository.seleccionarPorNombreLikeNative(nombre);
    }

    public List<Profesor> seleccionarTodosOrdenadoSalarioNative() {
        return this.profesorRepository.seleccionarTodosOrdenadoSalarioNative();
    }
    //criteria
    public List<Profesor> seleccionarTodosCriteria() {
        return this.profesorRepository.seleccionarTodosCriteria();
    }

    public List<Profesor> seleccionarPorNombreCriteria(String nombre) {
        return this.profesorRepository.seleccionarPorNombreCriteria(nombre);
    }

    public List<Profesor> seleccionarDinamicoCriteria(String nombre, String apellido) {
        return this.profesorRepository.seleccionarDinamicoCriteria(nombre, apellido);
    }

}
