public class BibliotecaAPP {
    public static void main(String[] args) throws Exception {
        Libro libro1 = new Libro("Cien años de soledad", "Gabriel García Márquez", "978-764523661", 25000);

        Libro libro2 = new Libro("María", "Jorge Isaacs", "978-8391200993", 30000);

        System.out.println("Libro 1\n=====================\nTitulo del libro: "+libro1.getTitulo()
        + "\nAutor: "+libro1.getAutor()
        +"\nisbn: "+libro1.getIsbn()
        +"\nprecio: "+libro1.getPrecio()+"\n");
        System.out.println("Libro 2\n=====================\nTitulo del libro: "+libro2.getTitulo() 
        + "\nAutor: "+libro2.getAutor()
        +"\nisbn: "+libro2.getIsbn()
        +"\nprecio: "+libro2.getPrecio()+"\n");
    }
}
