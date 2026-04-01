package com.gestion.mascotitas.model;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Mascotas 
{
    private int idMascota;
    private String nombre;
    private String especie;
    private String raza;
    private int edad;
    private float peso;
    private String runPropietario;
    private LocalDate fechaRegistro;
}
