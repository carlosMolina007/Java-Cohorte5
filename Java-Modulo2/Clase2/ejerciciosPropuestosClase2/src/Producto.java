public class Producto {

    private String nombre;
    private double precio;

    public Producto(String nombre, double precio){
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombreProducto(){
        return this.nombre;
    }

    public void setNombreProducto(String name){
        this.nombre = name;
    }

    public double getPrecio(){
        return this.precio;
    }

    public void setPrecio(double precioNuevo){
        this.precio = precioNuevo;
    }

}
