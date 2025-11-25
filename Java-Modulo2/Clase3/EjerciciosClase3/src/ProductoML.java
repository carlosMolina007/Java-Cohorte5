public class ProductoML {

    /*
    Superclase ProductoML con nombre, precio, y método mostrarProducto().
    Subclase ProductoTecnologia que añade garantiaMeses y sobrescribe mostrarProducto().
    */

    private String nombre;
    private double precio;
    
    public ProductoML(String nombre, double precio){
        this.nombre = nombre;
        this.precio = precio;
    }

    public String mostrarProducto(){
        return "Producto: "+nombre+"\nPrecio: "+precio;
    }


}
