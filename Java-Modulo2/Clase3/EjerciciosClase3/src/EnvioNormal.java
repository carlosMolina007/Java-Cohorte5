public class EnvioNormal extends EnvioAmazon{

    private double precioBase = super.calcularCosto();
    
    public EnvioNormal(double precio){
        super(precio);
    }

    @Override
    public double calcularCosto(){
        return precioBase + (precioBase * 0.1);
    }

}
