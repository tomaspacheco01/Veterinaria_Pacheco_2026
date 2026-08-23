package com.vetSystem.Service;

import com.vetSystem.Entity.Duenio;
import com.vetSystem.Repository.DuenioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@AllArgsConstructor
@Service//agregar a todos los servicios
public class DuenioService implements InterfaceService<Duenio> {
    private final DuenioRepository duenioRepository;

    @Override
    public Duenio registrarEntidad(Duenio duenio) {
        return duenioRepository.save(duenio);
    }

    @Override
    public Optional<Duenio> buscarPorId(Long id) {
        return duenioRepository.findById(id);
    }

    @Override
    public void eliminarEntidad(Long id) {
        Optional<Duenio> optional=duenioRepository.findById(id);
        if(optional.isPresent()){
            duenioRepository.deleteById(id);
        }
    }

    @Override
    public Duenio modificarEntidad(Duenio duenio) {
        return duenioRepository.save(duenio);
    }

    @Override
    public List<Duenio> listrarEntidades() {
        return duenioRepository.findAll();
    }

    @Override
    public Optional<Duenio> buscarPorString(String nombre) {
        return duenioRepository.findByNombre(nombre);
    }

   /* public Duenio registrarDuenio(Duenio duenio){
        return duenioRepository.save(duenio);
    }
    public Optional<Duenio> buscarPorId(Long id){
        return duenioRepository.findById(id);
    }
    public Optional <Duenio> buscarPorNombre(String nombre){
        return duenioRepository.findByNombre(nombre);
    }
    public List<Duenio> listartodos(){
        return duenioRepository.findAll();
    }

    public void eliminarDuenio(Long id){
        duenioRepository.deleteById(id);
    }

    public Duenio actualizarDuenio(Long id, Duenio duenio) {
        Optional<Duenio> duenioBuscado= duenioRepository.findById(id);
        if(duenioBuscado.isPresent()){
            Duenio duenioExiste= duenioBuscado.get();
            duenioExiste.setNombre(duenio.getNombre());
            duenioExiste.setApellido(duenio.getApellido());
            duenioExiste.setCedula(duenio.getCedula());
            duenioExiste.setTelefono(duenio.getTelefono());
            duenioExiste.setEmail(duenio.getEmail());

            return duenioRepository.save(duenioExiste);
        }
        return null;//no encontre ningun duenio con ese id
    }
*/

}
