package com.vetSystem.Service;

import com.vetSystem.Entity.Duenio;
import com.vetSystem.Entity.Mascota;
import com.vetSystem.Repository.DuenioRepository;
import com.vetSystem.Repository.MascotaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@AllArgsConstructor
@Service
public class MascotaService implements InterfaceService<Mascota> {
   @Autowired
    private MascotaRepository mascotaRepository;
    @Autowired
    private DuenioService duenioService;
    @Autowired
    private DuenioRepository duenioRepository;
    //crear


    @Override
    public Mascota registrarEntidad(Mascota mascota) {
        return mascotaRepository.save(mascota);
    }

    //leer
    public Optional<Mascota> buscarPorId(Long id){
        return mascotaRepository.findById(id);
    }

    @Override
    public void eliminarEntidad(Long id) {
        Optional<Mascota> mascotaBuscada= mascotaRepository.findById(id);
        if(mascotaBuscada.isPresent()){
            mascotaRepository.deleteById(id);
        }

    }

    @Override
    public Mascota modificarEntidad(Mascota mascota) {
        return mascotaRepository.save(mascota);
    }

    @Override
    public List<Mascota> listrarEntidades() {
        return mascotaRepository.findAll();
    }

    @Override
    public Optional<Mascota> buscarPorString(String nombre) {
        return mascotaRepository.findByNombreIgnoreCase(nombre);
    }

    public List<Mascota> listarMascotasByDuenio(Long duenioId){
        if(!duenioRepository.existsById(duenioId)){
            throw new EntityNotFoundException("Duenio no encontrado con id:"+ duenioId);
        }
        return mascotaRepository.findByDuenioId(duenioId);
    }

}
