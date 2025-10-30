package ejercicio3;
public class jugador extends Persona{
    private int numFed;

    public jugador (String nombre, String nif, String fechaNac, int numFed) {
        super(nombre,nif,fechaNac);
        this.numFed=numFed;


    }
    public int getNumFed(){
        return numFed;

    }
    public void setNumFed(int numFed) {
        this.numFed = numFed;
    }


    
}