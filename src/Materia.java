//Clase Padre Materia
public abstract class Materia {
    //Atributos
    private String Nombre;
    private int creditos;
    //getters y setters
    public String getNombre() {
        return Nombre;
    }
    public void setNombre(String nombre) {
        Nombre = nombre;
    }
    public void getCreditos(int creditos) {
        this.creditos = creditos;
    }
    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }
    //inicializamos objetos
    public Materia(String Nombre, int creditos) {
        this.Nombre = Nombre;
        this.creditos = creditos;
    }
    //Creamos un metodo
    public abstract double CalcularCalificacion();
}