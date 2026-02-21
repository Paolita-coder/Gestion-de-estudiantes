import java.util.ArrayList;

//Interface
public class EstudianteUniversitario implements Estudiante {
    //declarar atributos
    private String Matricula;
    private String Nombre;
    private String Materia;
    //ArrayList, atributos y constructores
    private ArrayList<Materia> Materias;
    public EstudianteUniversitario(String Matricula, String Nombre){
        Materias = new ArrayList<>();
        this.Nombre = Nombre;
        this.Matricula = Matricula;
    }
    //Getters
    public String getMatricula() {
        return Matricula;
    }
    public String getMateria() {
        return Materia;
    }

    @Override
    public void agregarMateria(Materia materia) {

    }

    @Override
    public double calcularPromedio() {
        return 0;
    }

    //Metodos
    @Override
    public void AgregarMateria(Materia materia) {
        Materias.add(materia);
    }
    public double CalcularPromedio() {
        if (Materias.isEmpty()) {
            return 0;
        }
        double suma = 0;
        for (Materia m : Materias) {
            suma += m.CalcularCalificacion();
        }
        return suma / Materias.size();
    }
}
