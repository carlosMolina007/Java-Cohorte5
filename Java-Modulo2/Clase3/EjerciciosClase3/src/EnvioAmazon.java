public class EnvioAmazon {
    
    /* 
    Superclase EnvioAmazon → calcularCosto().
    Subclases: EnvioNormal, EnvioPrime, EnvioInternacional (sobrescriben el método).
    */

    private double precioBase;

    public EnvioAmazon(double precioBase){
        this.precioBase = precioBase;
    }

    public double calcularCosto(){
       return precioBase;
    }
}
