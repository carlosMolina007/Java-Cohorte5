public class App {
    public static void main(String[] args) throws Exception {
        

        /*Ejercico 1 - Nivel 1, herencia */
        System.out.println("\n\n======================== Ejercico 1 ==============================");
        CreadorContenido ejemplo1 = new CreadorContenido("Luisito Comunica", 40000, "Viajes y documentales");

        ejemplo1.mostrarPerfil();


        /*Ejercico 2 - Nivel 1 */
        System.out.println("\n\n========================= Ejercico 2 ================================\n\n");
        ProductoTecnologia ejemplo2 = new ProductoTecnologia("Iphone 17", 1500, 12);
        System.out.println(ejemplo2.mostrarProducto());
        
        
        /*Ejercicio 3 - Nivel 2, sobreescritura + polimorfismo*/
        System.out.println("\n\n======================== Ejercicio 3 ================================\n\n");
        Cancion cancion = new Cancion();
        cancion.reproducir();
        System.out.println("\n");
        Podcast podcast = new Podcast();
        podcast.reproducir();

        /*Ejercico 4 - Nivel 2 */
        System.out.println("\n\n======================== Ejercicio 4 ================================\n\n");
        EnvioNormal envioNormal = new EnvioNormal(20000);
        System.out.println("Envío normal:\nPrecio base + 10% del valor del producto: "+envioNormal.calcularCosto());
        EnvioPrime envioPrime = new EnvioPrime(20000);
        System.out.println("\nEnvio prime:\nPrecio base + 30% del valor del producto: "+envioPrime.calcularCosto());
        EnvioInternacional envioInternacional = new EnvioInternacional(20000);
        System.out.println("\nEnvio internacional:\nPrecio base + 60% del valor del producto: "+envioInternacional.calcularCosto());

    }
}
