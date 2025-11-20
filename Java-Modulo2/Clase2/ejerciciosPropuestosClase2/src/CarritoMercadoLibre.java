import java.util.ArrayList;
import java.util.List;

public class CarritoMercadoLibre {

    private List <Producto> listProductos;

    public CarritoMercadoLibre(){
        listProductos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto){
        this.listProductos.add(producto);
    }

    public void mostrarProductos(){
        int numeroProducto = 0;
        for(Producto producto : listProductos){
            numeroProducto++;
            System.out.println("Producto N°"+numeroProducto+"\n=====================\n"
            +"Nombre del producto: "+producto.getNombreProducto()+"\nPrecio: "+producto.getPrecio()+"\n\n");
        }

        System.out.println("Costo total de su compra: "+ calcularTotal()+"\n\n=============================");
    }

    public double calcularTotal(){
        double costoTotal = 0;
        for(Producto productoCalcular : listProductos){
            costoTotal += productoCalcular.getPrecio();
        }

        return costoTotal;
    }

}
