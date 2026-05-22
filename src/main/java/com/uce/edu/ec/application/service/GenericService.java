package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Estudiante;
import com.uce.edu.ec.domain.repository.GenericRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public abstract class GenericService <T, ID> { //casos de uso estudiante

    @Inject
    private GenericRepository<T, ID> genericRepository;

    protected abstract GenericRepository<T, ID> getRepository();

    public void guardar(T entity){

        this.genericRepository.crear(entity);

    }

    public void actualizar(T entity){

        this.genericRepository.actualizar(entity);

    }

    public void eliminar(ID id){

        this.genericRepository.eliminarPorId(id);

    }

    public T buscar(ID id){

      return this.genericRepository.seleccionarPorId(id);

    }



}
