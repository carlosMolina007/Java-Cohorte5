public class UsuarioYoutube {

    /*
    Ejercicio 1
    Crea la clase UsuarioYouTube con atributos nombreUsuario, suscriptores y un método mostrarPerfil().
    Crea la subclase CreadorContenido que agrega categoria y sobrescribe mostrarPerfil().
    */
   protected String nombreUsuario;
   protected double suscriptores;

   public UsuarioYoutube(String nombreUsuario, double suscriptores){
    this.nombreUsuario = nombreUsuario;
    this.suscriptores = suscriptores;
   }

   public void mostrarPerfil(){}

}
