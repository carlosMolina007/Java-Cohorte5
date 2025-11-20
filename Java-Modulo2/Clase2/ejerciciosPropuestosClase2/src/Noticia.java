public class Noticia {

    private String titulo;
    private String categoria;
    private String contenido;
    private int vistas;

    public Noticia(String titulo, String categoria, String contenido){
        this.titulo = titulo;
        this.categoria = categoria;
        this.contenido = contenido;
        this.vistas = 95;
    }

    public void leer(){
        vistas++;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public void setCategoria(String categoria){
        this.categoria = categoria;
    }

    public void setContenido(String newContenido){
        if(vistas <= 100){
            this.contenido = newContenido;
        }else{
            System.out.println("Su noticia ya superó las 100 vistas, no se puede editar.");
        }
        
    }


    public void getDescription(){
        System.out.println("\nCategoria: "+categoria+"\nTitulo: "+titulo+"\nContenido: "+contenido+"\nVisitas: "+vistas);
    }


}
