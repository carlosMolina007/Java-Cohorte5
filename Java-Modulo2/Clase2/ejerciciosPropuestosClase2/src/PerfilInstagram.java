
public class PerfilInstagram {

    private String username;
    private double seguidores;
    private String biografia;


    public PerfilInstagram(){}

    public PerfilInstagram(String username, double seguidores, String biografia){
        this.username = username;
        this.seguidores = seguidores;
        this.biografia = biografia;
    }

    public String getUsername(){
        return this.username;
    }

    public void setUsername(String newUsername){
        this.username = newUsername;
    }

    public double getSeguidores(){
        return this.seguidores;
    }

    public void setNuevoSeguidor(){
        this.seguidores++;
    }

    public String getBiografia(){
        return this.biografia;
    }

    public void setBiografia(String newBiografia){
        this.biografia = newBiografia;
    }

    public void showDescripcion(){
        System.out.println("Username: "+username+"\nFollowers: "+seguidores+"\nBiografía: "+biografia+"\n\n");
    }
}
