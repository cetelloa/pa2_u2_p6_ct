package com.uce.edu.ec.infrastructure.repository;

import com.uce.edu.ec.domain.model.Estudiante;
import com.uce.edu.ec.domain.repository.EstudianteRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteRepositoryImpl implements EstudianteRepository {

    // Principal gestor que gestiona e implementa url (CRUD) de la base de datos
    @Inject
    private EntityManager em;

    @Override
    public void crearEstudiante(Estudiante estudiante) {
        this.em.persist(estudiante);
    }

    @Override
    public Estudiante seleccionarPorId(Integer id) {

        return this.em.find(Estudiante.class, id);

    }

    @Override
    public void actualizarEstudiante(Estudiante estudiante) {

        this.em.merge(estudiante);
        

        // merge -> dato ingresado con clave primaria
        // id -> actualizacion de datos

    }

    @Override
    public void eliminarPorId(Integer id) {

        this.em.remove(this.seleccionarPorId(id));

    }

}
