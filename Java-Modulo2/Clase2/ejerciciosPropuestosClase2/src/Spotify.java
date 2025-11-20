import java.util.ArrayList;
import java.util.List;

public class Spotify {

    private List<Cancion> listCanciones;

    public Spotify(){
        listCanciones = new ArrayList<>();
    }

    public void cancionMasReproducida(){
        int mayorReproducciones = 0;
        String nombreCancion = "";
        for(Cancion cancion : listCanciones){
            if (cancion.getReproducciones() > mayorReproducciones){
                mayorReproducciones = cancion.getReproducciones();
                nombreCancion = cancion.getTitulo();
            }
        }

        System.out.println("La canción más reproducida es: "+ nombreCancion + "\nCon un total de reproducciones: "+mayorReproducciones);
    }

    public void addCancion(Cancion cancion){
        listCanciones.add(cancion);
    }

}
