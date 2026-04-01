package com.gestion.mascotitas.repository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;
import com.gestion.mascotitas.model.Mascotas;

@Repository
public class MascotasRepository 
{
    private List<Mascotas> listaMascotas = new ArrayList<>();
    //Método que retorna todas las mascotas
    public List<Mascotas> obtenerMascotas()
    {
        return listaMascotas;
    }

    //Metodo para guardar en el Arreglo
    public Mascotas guardar(Mascotas mas)
    {
        listaMascotas.add(mas);
        return mas;
    }
    //buscamos por id de mascotas
     public Mascotas buscarPorId(int id)
    {
        for (Mascotas mascotas: listaMascotas)
        {
            if(mascotas.getIdMascota() == id)
            {
                return mascotas;
            }
        }
        return null;
    }
    public Mascotas updateMascotas(Mascotas mas) 
    {
        for (int i = 0; i < listaMascotas.size(); i++) 
        {
            if (listaMascotas.get(i).getIdMascota() == mas.getIdMascota()) 
            {
                listaMascotas.set(i, mas);
                return mas;
            }
        }
        return null;
    }
    //buscar por especie Perro
    public List<Mascotas> buscarEspeciePerro() 
    {
        List<Mascotas> mascotaPerro = new ArrayList<>();
        for (Mascotas mas : listaMascotas) 
        {
            if (mas.getEspecie().equalsIgnoreCase("Perro")) 
            {
                mascotaPerro.add(mas);
            }
        }
        return mascotaPerro;
    }
    //buscar por mayor a 5 años
    public List<Mascotas> buscarMayor5() 
    {
        List<Mascotas> mascotaPerro = new ArrayList<>();
        for (Mascotas mas : listaMascotas) 
        {
            if (mas.getEdad() > 5) 
            {
                mascotaPerro.add(mas);
            }
        }
        return mascotaPerro;
    }
}
