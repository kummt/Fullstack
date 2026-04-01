package com.gestion.mascotitas.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.gestion.mascotitas.model.Mascotas;
import com.gestion.mascotitas.service.MascotasService;

@RestController
@RequestMapping("/api/v1/mascotas")
public class MascotasController 
{
    @Autowired
    private MascotasService mascotasService;
    @GetMapping
    public List<Mascotas> listaMascotas()
    {
        return mascotasService.getMascotas();
    }
    @PostMapping
    public Mascotas agregarMascotas(@RequestBody Mascotas mas)
    {
        return mascotasService.saveMascotas(mas);
    }
    @GetMapping("{idMascota}")
    public Mascotas buscaMascotas(@PathVariable int idMascota)
    {
        return mascotasService.getMascotasId(idMascota);
    }
    @PutMapping("{idMascota}")
    public Mascotas actualizarMascotas(@PathVariable int idMascota, @RequestBody Mascotas mas)
    {
            return mascotasService.updateMascotas(mas);
    }
    //buscar por especie Perro
    @GetMapping("/especie")
    public List<Mascotas> buscarPorEspeciePerro()
    {
        return mascotasService.buscarEspeciePerro();
    }
     @GetMapping("/mayor5")
    public List<Mascotas> buscarMayor5()
    {
        return mascotasService.buscarMayores5();
    }
}
