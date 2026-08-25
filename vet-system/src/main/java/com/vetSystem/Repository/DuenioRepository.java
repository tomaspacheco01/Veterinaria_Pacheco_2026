package com.vetSystem.Repository;

import com.vetSystem.Entity.Duenio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DuenioRepository extends JpaRepository<Duenio,Long> {
    //quiero buscar por nombre HQL lenguaje basado en datos
    //se pueden agregar tdoos los que quiera porque suma, se puede utilizar ia y ver bien lo que raliza
    Optional<Duenio> findByNombre(String nombre);
    Optional<Duenio> findByEmail(String email);
    Optional<Duenio> findByNombreAndApellido(String nombre, String apellido);
    boolean existsByDni(Long dni);
}
