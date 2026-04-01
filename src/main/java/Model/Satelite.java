package Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Satelite {
    private int idSatelite;
    private String nombre;
    private String tipoMision;
    private String operador;
    private int altitudKm;
    private float pesoKilos;
    private String codigoTranspondedor;
    private LocalDate fechaLanzamiento;
}




