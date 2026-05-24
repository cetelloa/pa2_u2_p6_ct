package com.uce.edu.ec.infrastructure.repository;

import java.util.List;

import com.uce.edu.ec.domain.model.Estudiante;
import com.uce.edu.ec.domain.repository.EstudianteRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;


@ApplicationScoped
public class EstudianteRepositoryImpl extends GenericRepositoryImpl<Estudiante, Integer>
        implements EstudianteRepository {

    // Principal gestor que gestiona e implementa url (CRUD) de la base de datos
    @Inject
    private EntityManager em;

    @Override
    public void crear(Estudiante estudiante) {
        this.em.persist(estudiante);
    }

    @Override
    public Estudiante seleccionarPorId(Integer id) {

        return this.em.find(Estudiante.class, id);

    }

    @Override
    public void actualizar(Estudiante estudiante) {

        this.em.merge(estudiante);

        // merge -> dato ingresado con clave primaria
        // id -> actualizacion de datos

    }

    @Override
    public void eliminarPorId(Integer id) {

        this.em.remove(this.seleccionarPorId(id));

    }

    @Override
    public List<Estudiante> seleccionarTodos() {

        // siuempre con un alias y se trabaja con la clase no con la tabla
        TypedQuery<Estudiante> myQuery = this.em.createQuery("SELECT e from Estudiante e", Estudiante.class);
        return myQuery.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarPorNombre(String nombre) {
        TypedQuery<Estudiante> myQuery = this.em.createQuery("SELECT e FROM Estudiante e WHERE e.nombre = :nombre1",
                Estudiante.class);
        myQuery.setParameter("nombre1", nombre);
        return myQuery.getResultList();

    }

    @Override
    public Estudiante seleccionarPorCedula(String cedula) {

        TypedQuery<Estudiante> myQuery = this.em.createQuery("SELECT e FROM Estudiante e WHERE e.cedula = :cedula",
                Estudiante.class);
        myQuery.setParameter("cedula", cedula);
        // return myQuery.getSingleResult();
        // return myQuery.getResultList().get(0);
        return myQuery.getResultList().getFirst();

    }

    @Override
    protected Class<Estudiante> getEntityClass() {
        return Estudiante.class;
    }

    @Override
    protected String getEntityName() {
        return "Estudiante";
    }

}
