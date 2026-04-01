package Repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import Model.Satelite;

@Repository
public class RepositorioSatelite {

    @Autowired
    private List<Satelite> ListarSatelites = new ArrayList<>();
    private int nextId = 1;

    public List<Satelite> ObtenerTodosLosSatelites() {
        return ListarSatelites;
    }

    public Satelite AgregarSatelite(Satelite Sat) {
        Sat.setIdSatelite(nextId++);
        ListarSatelites.add(Sat);
        return Sat;
    }

    public Satelite buscarSatelitesPorID(int id) {
        for (Satelite satelite : ListarSatelites ) 
        {
            if(satelite.getIdSatelite() == id) 
            {
                return satelite;
            }
        }
        return null;
    }

    public Satelite actualizarSatelite(Satelite Sat){
        for (int i = 0; i < ListarSatelites.size(); i++){
            if(ListarSatelites.get(i).getIdSatelite()== Sat.getIdSatelite()) {
                ListarSatelites.set(i, Sat);
                return Sat;
            }
        }
        return null;
    }

    public boolean eliminarSatelite (int id){
        return ListarSatelites.removeIf(s -> s.getIdSatelite() == id);
    }

    public List<Satelite> buscarTipoMisionComunicaciones() 
    {
        List<Satelite> SateliteComunicaciones = new ArrayList<>();
        for (Satelite sat : ListarSatelites) 
        {
            if (sat.getTipoMision().equalsIgnoreCase("Comunicaciones")) 
            {
                SateliteComunicaciones.add(sat);
            }
        }
        return SateliteComunicaciones;

    }

    public List<Satelite> buscarMenorA500km(){
        List<Satelite> SatelitesMenorA500km = new ArrayList<>();
        for (Satelite sat : ListarSatelites) {
            if (sat.getAltitudKm() < 500) {
                SatelitesMenorA500km.add(sat);
            }
        }
        return SatelitesMenorA500km;
    }








    

}
