public class CreadorContenido extends UsuarioYoutube{
    /*
    Crea la clase UsuarioYouTube con atributos nombreUsuario, suscriptores y un método mostrarPerfil().
    Crea la subclase CreadorContenido que agrega categoria y sobrescribe mostrarPerfil().
    */
    private String categoria;

    public CreadorContenido(String nombreUsuario, double suscriptores, String categoria){
        super(nombreUsuario, suscriptores);
        this.categoria = categoria;
    }

    @Override
    public void mostrarPerfil(){
        System.out.println("Canal: "+nombreUsuario+"\nN° suscriptores: "+suscriptores+"\nCategoría: "+categoria);
    }



}
