public class EnvioInternacional extends EnvioAmazon {
    
    private double precioBase = super.calcularCosto();
    
    public EnvioInternacional(double precio){
        super(precio);
    }

    @Override
    public double calcularCosto(){
        return precioBase + (precioBase * 0.6);
    }

}
