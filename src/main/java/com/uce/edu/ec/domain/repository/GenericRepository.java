package com.uce.edu.ec.domain.repository;

public interface GenericRepository <T, ID> {
    
    void crear(T entity);
    T seleccionarPorId(ID id);
    void actualizar(T entity);
    void eliminarPorId(ID id);

}
