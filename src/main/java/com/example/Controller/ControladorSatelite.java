package com.example.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import com.Service.ServicioSatelite;

import Model.Satelite;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/api/v1/Satelites")
public class ControladorSatelite {
    @Autowired
    private ServicioSatelite servicioSatelite;

    @GetMapping
    public List<Satelite> ListaSatelites() {
        return servicioSatelite.getSatelites();
    }

    @PostMapping
    public Satelite agregarSateites(@RequestBody Satelite sat) {
        
        return servicioSatelite.postSatelite(sat);
    }

    @GetMapping("/{id}")
    public Satelite obtenerSatelite(@PathVariable int id) {
        return servicioSatelite.getSatelitePorID(id);
    }
    
    @PutMapping("/{id}")
    public Satelite actualizarSatelite(@RequestBody Satelite sat) {
        return servicioSatelite.putSatelite(sat);
    }

    @GetMapping("/comunicaciones")
    public List<Satelite> obtenerSatelitesComunicaciones() {
        return servicioSatelite.obtenerSatelitesComunicaciones();
    }
     @GetMapping("/menorA500km")
    public List<Satelite> obtenerSatelitesMenorA500km() {
        return servicioSatelite.obtenerSatelitesMenorA500km();
    }
}
