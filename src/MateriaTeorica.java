//Clase hija MateriaTeorica - herencia
public class MateriaTeorica extends Materia {
    //atributos y constructores
    private double Examenes;
    private double Tareas;
    public MateriaTeorica(String Nombre, int creditos,
                          double Examenes, double Tareas) {
        super(Nombre, creditos);
        this.Tareas = Tareas;
        this.Examenes = Examenes;
    }
    //Metodo
    public double CalcularCalificacion;
    //Metodo de evaluacion teoria
//Examenes 60%
//Tareas 40%
    @Override
    public double CalcularCalificacion(){
        return (Examenes) +
                (Tareas);
    }
}


