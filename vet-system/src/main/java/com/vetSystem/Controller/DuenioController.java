package com.vetSystem.Controller;

import com.vetSystem.Entity.Duenio;
import com.vetSystem.Entity.Mascota;
import com.vetSystem.Service.DuenioService;
import com.vetSystem.Service.MascotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.print.DocFlavor;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/duenio")

public class DuenioController {
    @Autowired
    private DuenioService duenioService;
    @Autowired
    private MascotaService mascotaService;

    @PostMapping
    public Duenio registrarDuenio(@RequestBody Duenio duenio){
        return duenioService.registrarEntidad(duenio);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Duenio>> buscarPorId(@PathVariable Long id){
        Optional<Duenio> duenioBuscado= duenioService.buscarPorId(id);
        if(duenioBuscado.isPresent()){
            return ResponseEntity.ok(duenioBuscado);
        }else{
            return  ResponseEntity.notFound().build();
        }
    }
    @GetMapping//lista todos los duenios agregando solo /duenio
    public ResponseEntity<List<Duenio>> listartodos(){
        List<Duenio> duenios= duenioService.listrarEntidades();
        if(duenios.isEmpty()){
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.ok(duenios);
        }
    }
    @GetMapping("/nombre/")
    public ResponseEntity<Duenio> buscarPorNombre(@RequestParam String nombre){
        Optional<Duenio> duenioBuscado= duenioService.buscarPorString(nombre);
        if(duenioBuscado.isPresent()){
            return  ResponseEntity.ok(duenioBuscado.get());
        }else{
            return ResponseEntity.notFound().build();
        }

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarDuenio(@PathVariable Long id){
        Optional<Duenio> duenioBuscado=duenioService.buscarPorId(id);
        if(duenioBuscado.isPresent()){
            duenioService.eliminarEntidad(id);
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.notFound().build();
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<Duenio> actualizarDuenio(@PathVariable Long id, @RequestBody Duenio duenio){
        Optional<Duenio> duenioBuscado=duenioService.buscarPorId(id);//primero buscamos si el duenio que queremos modificar existe
        if(duenioBuscado.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        Duenio duenioActualizado= duenioService.modificarEntidad(duenio);
        return ResponseEntity.ok(duenioActualizado);

    }
    @GetMapping("/{id}/mascotas")
    public ResponseEntity<List<Mascota>> listarMascotaPorDuenio(@PathVariable Long id){
        List<Mascota> mascotas=mascotaService.listarMascotasByDuenio(id);
        if(mascotas.isEmpty()){
            return ResponseEntity.notFound().build();
        }else{
            return  ResponseEntity.ok(mascotas);
        }
    }

}
