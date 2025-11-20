public class Cancion {
    
    private String titulo;
    private String artista;
    private double duracion;
    private int reproducciones;

    
    public Cancion(String titulo, String artisa, double duracion, int reproducciones){
        this.titulo = titulo;
        this.artista = artisa;
        this.duracion = duracion;
        this.reproducciones = reproducciones;
    }

    public void reproducir(){
        this.reproducciones++;
        System.out.println("Reproduciendo canción... "+titulo);
    }

    public void mostrarCancion(){
    System.out.println("Titulo de la canción: "+titulo+"\nArtisa: "+artista+"\nDuración: "
    +duracion+"minutos\nCantidad de reproducciones: "+reproducciones+"\n");
    }

    public int getReproducciones(){
        return this.reproducciones;
    }

    public String getTitulo(){
        return this.titulo;
    }

}
