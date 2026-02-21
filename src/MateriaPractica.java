//Clase hija 2 - herencia
public class MateriaPractica extends Materia {

    //Atributos y constructores
    public MateriaPractica(String Nombre, int creditos, double Laboratorios,
                           double ProyectoFinal) {
        super(Nombre, creditos);
        this.Laboratorios = Laboratorios;
        this.ProyectoFinal = ProyectoFinal;
    }
//Metodo de evaluacion en la materia practica
//Proyecto final 60%
//Laboratorios 40%

    //Atributos
    private double ProyectoFinal;
    private double Laboratorios;

    //Metodo
    public double CalcularCalificacion() {
        return (ProyectoFinal) +
                (Laboratorios);
    }
}