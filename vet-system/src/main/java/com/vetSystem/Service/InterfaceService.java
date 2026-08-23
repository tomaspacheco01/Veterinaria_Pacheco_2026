package com.vetSystem.Service;

import java.util.List;
import java.util.Optional;

public interface InterfaceService<T> {

    T registrarEntidad(T t);
    Optional<T> buscarPorId(Long id);
    void eliminarEntidad(Long id);
    T modificarEntidad(T t);
    List<T> listrarEntidades();
    Optional<T> buscarPorString(String nombre);
}
