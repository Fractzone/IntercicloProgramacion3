package com.LogisticaExpress.CapaDatos;

import java.util.List;

public interface IRepository<T> {

    T guardar(T entity);
    List<T> listar();

}
