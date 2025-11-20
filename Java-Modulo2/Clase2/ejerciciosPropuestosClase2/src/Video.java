public class Video {

    private String titulo;
    private String creador;
    private int likes;
    private int vistas;

    public Video(String titulo, String creador){
        this.titulo = titulo;
        this.creador = creador;
        this.likes = 0;
        this.vistas = 0;
    }


    public void darLike(){
        likes++;
    }

    public void verVideo(){
        vistas++;
    }

    public void getDescription(){
        System.out.println("Titulo: "+ titulo + "\nCreador: "+creador
        +"\nCantidad de likes: "+likes+"\nCantidad de vistas: "+vistas);
    }

}
