public class Libro {

    private String titulo;
    private String autor;
    private String isbn;
    private double precio;

    public Libro(){}

    public Libro(String titulo, String autor, String isbn, double precio){
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.precio = precio;
    }

    public String getTitulo(){
        return this.titulo;
    }
    
    public String getAutor(){
        return this.autor;
    }

    public String getIsbn(){
        return this.isbn;
    }

    public double getPrecio(){
        return this.precio;
    }
    
}
