public class PedidoRappi {

    private String restaurante;
    private String plato;
    private double precio;
    private String estado = "Pendiente";

    public PedidoRappi(String restaurante, String plato, double precio){
        this.restaurante = restaurante;
        this.plato = plato;
        this.precio = precio;
    }

    public String getRestaurante(){
        return this.restaurante;
    }

    public String getPlato(){
        return this.plato;
    }

    public double getPrecio(){
        return this.precio;
    }

    public void cambiarEstadoPedido(){
        switch (estado) {
            case "Pendiente":
                System.out.println("El estado del pedido es: " + estado+"\n");
                estado = "Recogido";
                break;
            case "Recogido":
                System.out.println("El estado del pedido es: " + estado+"\n");
                estado = "Entregando";
                break;
            case "Entregando":
                System.out.println("El estado del pedido es: " + estado+"\n");
                estado = "Entregado";
                break;
            default:
                System.out.println("El estado del pedido es: Entregado\n\n===========================\n\n");
                break;
        }
    }

    public void mostrarPedido(){
        System.out.println("Restaurante: "+restaurante+"\nProducto/plato: "+plato+"\nPrecio total: "+precio+"\n");
    }
}
