package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Materia;
import com.uce.edu.ec.domain.repository.MateriaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class MateriaService {
    @Inject
    private MateriaRepository materiaRepository;

    public void crearMateria(Materia materia) {
        this.materiaRepository.crearMateria(materia);
    }

    public Materia buscarMateriaPorId(Integer id) {
        return this.materiaRepository.buscarMateriaPorId(id);
    }
}
