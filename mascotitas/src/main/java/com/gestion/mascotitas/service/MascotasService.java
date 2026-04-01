package com.gestion.mascotitas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gestion.mascotitas.model.Mascotas;
import com.gestion.mascotitas.repository.MascotasRepository;

@Service
public class MascotasService 
{
    @Autowired
    private MascotasRepository mascotasRepository;
    //todas las mascotas, llamo a repository
    public List<Mascotas> getMascotas()
    {
        return mascotasRepository.obtenerMascotas();
    }
    //guardar
    public Mascotas saveMascotas(Mascotas mas)
    {
        return mascotasRepository.guardar(mas);
    }
    //buscar por id
    public Mascotas getMascotasId(int id)
    {
        return mascotasRepository.buscarPorId(id);
    }
    //actualizar
    public Mascotas updateMascotas(Mascotas mas)
    {
        return mascotasRepository.updateMascotas(mas);
    }
    //mostrar especie Perro
    public List<Mascotas> buscarEspeciePerro() 
    {
        return mascotasRepository.buscarEspeciePerro();
    }
    //Mayores a 5 años
    public List<Mascotas> buscarMayores5() 
    {
        return mascotasRepository.buscarMayor5();
    }
}
