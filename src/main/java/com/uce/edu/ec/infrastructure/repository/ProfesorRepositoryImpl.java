package com.uce.edu.ec.infrastructure.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.uce.edu.ec.domain.model.Profesor;
import com.uce.edu.ec.domain.repository.ProfesorRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class ProfesorRepositoryImpl extends GenericRepositoryImpl<Profesor, Integer>
        implements ProfesorRepository {

    @Inject
    private EntityManager em;

    @Override
    protected Class<Profesor> getEntityClass() {
        return Profesor.class;
    }

    @Override
    protected String getEntityName() {
        return "Profesor";
    }

    @Override
    public Profesor seleccionarPorEspecialidad(String especialidad) {
        TypedQuery<Profesor> query = this.em.createQuery(
                "SELECT p FROM Profesor p WHERE p.especialidad = :especialidad", Profesor.class);
        query.setParameter("especialidad", especialidad);
        return query.getSingleResult();
    }

    @Override
    public Profesor buscarPorEmail(String email) {
        TypedQuery<Profesor> query = this.em.createQuery(
                "SELECT p FROM Profesor p WHERE p.email = :email", Profesor.class);
        query.setParameter("email", email);
        return query.getSingleResult();
    }

    @Override
    public List<Profesor> buscarPorMateria(String materia) {
        TypedQuery<Profesor> query = this.em.createQuery(
                "SELECT p FROM Profesor p WHERE p.materia = :materia", Profesor.class);
        query.setParameter("materia", materia);
        return query.getResultList();
    }

    @Override
    public List<Profesor> buscarPorSalario(double salario) {
        TypedQuery<Profesor> query = this.em.createQuery(
                "SELECT p FROM Profesor p WHERE p.salario = :salario", Profesor.class);
        query.setParameter("salario", salario);
        return query.getResultList();
    }

    @Override
    public List<Profesor> buscarPorIniciales(String iniciales) {
        TypedQuery<Profesor> query = this.em.createQuery(
                "SELECT p FROM Profesor p WHERE p.nombre LIKE :iniciales OR p.apellido LIKE :iniciales", Profesor.class);
        query.setParameter("iniciales", iniciales + "%");
        return query.getResultList();
    }


     //NamedQuery
    @Override
    public List<Profesor> seleccionarPorGenero(String genero) {

        Query myQuery = this.em.createNamedQuery("Profesor.buscarPorGenero");
        myQuery.setParameter("genero", genero);
        return myQuery.getResultList();

    }

    @Override
    public List<Profesor> seleccionarPorGeneroTyped(String genero) {

        TypedQuery<Profesor> myQuery = this.em.createNamedQuery("Profesor.buscarPorGenero", Profesor.class);
        myQuery.setParameter("genero", genero);
        return myQuery.getResultList();

    }

    @Override
    public List<Profesor> seleccionarPorRangoFecha(LocalDate inicio, LocalDate fin) {
    
        TypedQuery<Profesor> myQuery = this.em.createNamedQuery("Profesor.buscarPorRangoFecha", Profesor.class);
        myQuery.setParameter("inicio", inicio);
        myQuery.setParameter("fin", fin);
        return myQuery.getResultList();
    }

    @Override
    public Long seleccionarContar() {
    
        TypedQuery<Long> myQuery = this.em.createNamedQuery("Profesor.contar", Long.class);
        return myQuery.getSingleResult();
    }

        //native queries

    @Override
    public List<Profesor> seleccionarTodosNative() {
   
        Query myQuery = this.em.createNativeQuery("SELECT * FROM profesor",
                Profesor.class);
        return myQuery.getResultList();

    }

    @Override
    public List<Profesor> seleccionarPorRangoSalarioNative(Double salarioMin, Double salarioMax) {
        Query myQuery = this.em.createNativeQuery(
                "SELECT * FROM profesor WHERE prof_salario BETWEEN ? AND ?",
                Profesor.class);
        myQuery.setParameter(1, salarioMin);
        myQuery.setParameter(2, salarioMax);
        return myQuery.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorNombreLikeNative(String nombre) {
        Query myQuery = this.em.createNativeQuery(
                "SELECT * FROM profesor WHERE prof_nombre LIKE ?",
                Profesor.class);
        myQuery.setParameter(1, nombre + "%");
        return myQuery.getResultList();
    }

    @Override
    public List<Profesor> seleccionarTodosOrdenadoSalarioNative() {
        Query myQuery = this.em.createNativeQuery(
                "SELECT * FROM profesor ORDER BY prof_salario DESC",
                Profesor.class);
        return myQuery.getResultList();
    }

    //criteria queries
     @Override
    public List<Profesor> seleccionarTodosCriteria() {

        CriteriaBuilder cb = this.em.getCriteriaBuilder();

        CriteriaQuery<Profesor> myQuery = cb.createQuery(Profesor.class);

        Root<Profesor> root = myQuery.from(Profesor.class);

        myQuery.select(root);

        TypedQuery<Profesor> query = this.em.createQuery(myQuery);

        return query.getResultList();

    }

    @Override
    public List<Profesor> seleccionarPorNombreCriteria(String nombre) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> myQuery = cb.createQuery(Profesor.class);
        Root<Profesor> root = myQuery.from(Profesor.class);
        
        Predicate predicado1 = cb.equal(root.get("nombre"), nombre);
        myQuery.select(root).where(predicado1);
        TypedQuery<Profesor> query = this.em.createQuery(myQuery);

        return query.getResultList();

    }

    @Override
    public List<Profesor> seleccionarDinamicoCriteria(String nombre, String apellido) {

        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> myQuery = cb.createQuery(Profesor.class);
        Root<Profesor> root = myQuery.from(Profesor.class);

        List<Predicate> predicados = new ArrayList<>();

        if (nombre != null) {
            Predicate predicado1 = cb.equal(root.get("nombre"), nombre);
            predicados.add(predicado1);
        }

        if (apellido != null) {
            Predicate predicado2 = cb.equal(root.get("apellido"), apellido);
            predicados.add(predicado2);
        }

        myQuery.select(root).where(predicados);
        TypedQuery<Profesor> query = this.em.createQuery(myQuery);

        return query.getResultList();
    }


}
