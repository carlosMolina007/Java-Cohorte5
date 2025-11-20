public class Personaje {

    private String nombre;
    private Item itemAsignado;
    private float vida;
    private float escudo;

    public Personaje(String nombre, Item itemAsignado, float escudo){
        this.nombre = nombre;
        this.itemAsignado = itemAsignado;
        this.vida = 100;
        this.escudo = escudo;
    }

    public void setVida(float newVida) {
        if (newVida > 0){
            this.vida = newVida;
        }else{
            System.out.println("No puedes asignar una cantidad de vida menor a 1");
        }
        
    }

    public void setEscudo(float newEscudo) {
        if (newEscudo >= 0){
            this.escudo = newEscudo;
        }else{
            System.out.println("No puedes asignar una cantidad de escudo menor a 0");
        }
        
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setItemAsignado(Item newItem) {
        this.itemAsignado = newItem;
    }

    public float getEscudo() {
        return this.escudo;
    }
    public Item getItemAsignado() {
        return this.itemAsignado;
    }
    public String getNombre() {
        return this.nombre;
    }
    public float getVida() {
        return this.vida;
    }

    public void showPersonaje(){
        System.out.println("Nombre del personaje: "+nombre+"\nPuntos de vida: "+vida+"\nPuntos de escudo: "+escudo+"\nObjeto equipado: " + itemAsignado.getItemNombre());
    }


}
