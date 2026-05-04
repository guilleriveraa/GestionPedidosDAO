package com.gestor.dao;

import java.util.List;

public interface DAO<T> {
    void create(T t);           // Crear (INSERT)
    T read(int id);             // Leer uno (SELECT por ID)
    void update(T t);           // Actualizar (UPDATE)
    void delete(int id);        // Eliminar (DELETE)
    List<T> readAll();          // Leer todos (SELECT *)
}