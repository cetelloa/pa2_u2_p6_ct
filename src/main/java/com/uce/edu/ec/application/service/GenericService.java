package com.uce.edu.ec.application.service;

import java.util.List;

import com.uce.edu.ec.domain.repository.GenericRepository;

public abstract class GenericService<T, ID> {

    protected abstract GenericRepository<T, ID> getRepository();

    public void guardar(T entidad) {
        this.getRepository().crear(entidad);
    }

    public void actualizar(T entidad) {
        this.getRepository().actualizar(entidad);
    }

    public void eliminarPorId(ID id) {
        this.getRepository().eliminarPorId(id);
    }

    public T buscarPorId(ID id) {
        return this.getRepository().seleccionarPorId(id);
    }

    public List<T> buscarTodos() {
        return this.getRepository().seleccionarTodos();
    }

}
