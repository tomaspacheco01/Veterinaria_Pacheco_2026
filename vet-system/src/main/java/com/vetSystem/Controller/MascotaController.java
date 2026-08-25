package com.vetSystem.Controller;

import com.vetSystem.Entity.Mascota;
import com.vetSystem.Repository.MascotaRepository;
import com.vetSystem.Service.MascotaService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/mascota")
public class MascotaController {
    @Autowired
    private MascotaService mascotaService;
   @PostMapping
    public Mascota registrarMascota(@RequestBody Mascota mascota){
       return mascotaService.registrarEntidad(mascota);
   }
   @GetMapping("/{id}")
    public ResponseEntity<Optional<Mascota>> buscarPorId(@PathVariable Long id){
       Optional<Mascota> mascotaBuscada= mascotaService.buscarPorId(id);
       if(mascotaBuscada.isPresent()){
           return ResponseEntity.ok(mascotaBuscada);
       }else{
           return ResponseEntity.notFound().build();
       }
   }
   @GetMapping
    public ResponseEntity<List<Mascota>> listarMascotas(){
       List<Mascota> mascotas= mascotaService.listrarEntidades();
       if(mascotas.isEmpty()){
           return ResponseEntity.noContent().build();
       }else{
           return ResponseEntity.ok(mascotas);
       }
   }

   @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMAscota(@PathVariable Long id){
       Optional<Mascota> mascotaBuscada=mascotaService.buscarPorId(id);
       if(mascotaBuscada.isPresent()){
           mascotaService.eliminarEntidad(id);
           return ResponseEntity.noContent().build();
       }else{
           return ResponseEntity.notFound().build();
       }
   }
   @PutMapping("/{id}")
    public ResponseEntity<Mascota> actualizarMascota(@PathVariable Long id,@RequestBody Mascota mascota){
       Optional<Mascota> mascotaBuscada=mascotaService.buscarPorId(id);
       if(mascotaBuscada.isEmpty()){
           return ResponseEntity.notFound().build();
       }
       Mascota mascotaActualizada= mascotaService.modificarEntidad(mascota);
       return ResponseEntity.ok(mascotaActualizada);
   }

}
