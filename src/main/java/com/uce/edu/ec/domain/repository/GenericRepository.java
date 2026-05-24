package com.uce.edu.ec.domain.repository;

import java.util.List;

public interface GenericRepository<T, ID> {

    void crear(T entidad);

    T seleccionarPorId(ID id);

    void actualizar(T entidad);

    void eliminarPorId(ID id);

    List<T> seleccionarTodos();

}
