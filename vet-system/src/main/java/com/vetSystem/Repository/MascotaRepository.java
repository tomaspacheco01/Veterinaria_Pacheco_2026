package com.vetSystem.Repository;

import com.vetSystem.Entity.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MascotaRepository extends JpaRepository<Mascota,Long> {
    Iterable<Long> id(Long id);
    Optional<Mascota> findByRazaIgnoreCase(String raza);
    List<Mascota> findByDuenioId(Long DuenioId);
    long countByEspecie(String especie);// probar con y sin mayusc
    Optional<Mascota> findByNombreIgnoreCase(String nombre);
    boolean existsByNombreAndDuenioId(String nombre, Long DuenioId);
}
