package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.repository.GenericRepository;

public abstract class GenericService<T, ID> {

    protected abstract GenericRepository<T, ID> getRepository();

    public void guardar(T entity) {
        this.getRepository().crear(entity);
    }

    public void actualizar(T entity) {
        this.getRepository().actualizar(entity);
    }

    public void eliminar(ID id) {
        this.getRepository().eliminarPorId(id);
    }

    public T buscar(ID id) {
        return this.getRepository().seleccionarPorId(id);
    }

}
