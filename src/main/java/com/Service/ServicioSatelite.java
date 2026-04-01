package com.Service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Model.Satelite;
import Repository.RepositorioSatelite;

@Service
public class ServicioSatelite {
    @Autowired
    private RepositorioSatelite repositorioSatelite;
    private int nextId = 1;
    //get satelites
    public List<Satelite> getSatelites() {
        return repositorioSatelite.ObtenerTodosLosSatelites();
    }

    public Satelite postSatelite(Satelite Sat){
        validarTipoMision(Sat.getTipoMision());
        validarFechaLanzamiento(Sat.getFechaLanzamiento().toString());
        Sat.setIdSatelite(nextId++);
        return repositorioSatelite.AgregarSatelite(Sat);
    }

    public Satelite getSatelitePorID(int id){
        return repositorioSatelite.buscarSatelitesPorID(id);
    }

    public Satelite putSatelite(Satelite Sat){
        validarTipoMision(Sat.getTipoMision());
        validarFechaLanzamiento(Sat.getFechaLanzamiento().toString());
        return repositorioSatelite.actualizarSatelite(Sat);
    }

    public String deleteSatelite(int id){
        if (repositorioSatelite.eliminarSatelite(id)) {
            return "el Satelite se elimino correctamente"; // Retorna null si se eliminó correctamente
        } else {
            return "Error al eliminar el Satelite" + id; // Retorna el satélite si no se eliminó
        }
    }


    public void validarTipoMision(String tipoMision) {
        if (!(tipoMision.equalsIgnoreCase("Comunicaciones") || 
              tipoMision.equalsIgnoreCase("Meteorologico") || 
              tipoMision.equalsIgnoreCase("Espionaje"))) {
                throw new RuntimeException("tipo de mision no valido");
        }
    }

    public void validarFechaLanzamiento(String fechaLanzamiento) {
        try {
            LocalDate fecha = LocalDate.parse(fechaLanzamiento);
            if (fecha.isAfter(LocalDate.now())) {
                throw new RuntimeException("Error: fecha de lanzamiento no puede ser futura");
            }
        } catch (DateTimeParseException e) {
            throw new RuntimeException("Error:fecha de lanzamiento no valida");
        }
    }

    public List<Satelite> obtenerSatelitesComunicaciones() {
        return repositorioSatelite.buscarTipoMisionComunicaciones();
    }

    public List<Satelite> obtenerSatelitesMenorA500km() {
        return repositorioSatelite.buscarMenorA500km();
    }



    

}
