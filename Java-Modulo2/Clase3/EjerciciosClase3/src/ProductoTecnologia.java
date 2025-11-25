public class ProductoTecnologia extends ProductoML {

    private int garantiaMeses;

    public ProductoTecnologia(String nombre, double precio, int garantiaMeses){
        super(nombre, precio);
        this.garantiaMeses = garantiaMeses;
    }

    public String mostrarProductoPadre(){
        return super.mostrarProducto();
    }

    @Override
    public String mostrarProducto(){
        return mostrarProductoPadre() + "\nMeses de garantía: "+garantiaMeses;
    }

}
