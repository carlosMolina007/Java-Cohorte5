public class CuentaUsuario {

    private String password;
    private String email;
    private int intentos;


    public CuentaUsuario(String email, String password){
        this.email = email;
        this.password = password;
    }

    public void validarCredenciales(String emailIngresado, String passwordIngresada){
        intentos = 3;
        for (int i = 0; i < 3; i++){
            if (email.equals(emailIngresado) && password.equals(passwordIngresada)) {
                System.out.println("Ingreso válido\n");
                break;
            }else{
                intentos--;
                System.out.println("Las credenciales no coinciden, te quedan: "+intentos + " intentos\n");
                
            }
        }if(intentos == 0){
    System.out.println("Bloqueando la cuenta...\n\n");
        }
    }

}
