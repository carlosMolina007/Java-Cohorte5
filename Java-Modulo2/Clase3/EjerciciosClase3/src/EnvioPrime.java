public class EnvioPrime extends EnvioAmazon{

    private double precioBase = super.calcularCosto();
    
    public EnvioPrime(double precio){
        super(precio);
    }

    @Override
    public double calcularCosto(){
        return precioBase + (precioBase * 0.3);
    }

}
