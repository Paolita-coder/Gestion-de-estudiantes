import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<EstudianteUniversitario> estudiantes = new ArrayList<>();
        int opcion;
        //Imprimiendo opciones
        do {
            System.out.println("\n=== SISTEMA DE GESTIÓN ACADÉMICA ===");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Agregar materia a estudiante");
            System.out.println("3. Calcular promedio de estudiante");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            //Creando menu con switch
            switch (opcion) {
                case 1:
                    System.out.print("Ingrese matrícula: ");
                    String matricula = scanner.nextLine();
                    System.out.print("Ingrese nombre: ");
                    String nombre = scanner.nextLine();
                    EstudianteUniversitario nuevo =
                            new EstudianteUniversitario(matricula, nombre);
                    estudiantes.add(nuevo);
                    System.out.println("Estudiante registrado correctamente.");
                    break;
                case 2:
                    System.out.print("Ingrese matrícula del estudiante: ");
                    String matBuscar = scanner.nextLine();
                    EstudianteUniversitario estudianteEncontrado = null;

                    for (EstudianteUniversitario e : estudiantes) {
                        if (e.getMatricula().equals(matBuscar)) {
                            estudianteEncontrado = e;
                            break;
                        }
                    }
                    if (estudianteEncontrado == null) {
                        System.out.println("Estudiante no encontrado.");
                        break;
                    }
                    System.out.println("Seleccione tipo de materia:");
                    System.out.println("1. Teórica");
                    System.out.println("2. Práctica");
                    int tipo = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Nombre de la materia: ");
                    String nombreMateria = scanner.nextLine();
                    System.out.print("Créditos: ");
                    int creditos = scanner.nextInt();
                    if (tipo == 1) {
                        System.out.print("Nota exámenes: ");
                        double examenes = scanner.nextDouble();
                        System.out.print("Nota tareas: ");
                        double tareas = scanner.nextDouble();
                        Materia materia =
                                new MateriaTeorica(nombreMateria, creditos,
                                        examenes, tareas);
                        estudianteEncontrado.AgregarMateria(materia);
                    } else if (tipo == 2) {
                        System.out.print("Nota proyecto final: ");
                        double proyecto = scanner.nextDouble();
                        System.out.print("Nota laboratorios: ");
                        double laboratorios = scanner.nextDouble();
                        double ProyectoFinal = 0;
                        Materia materia =
                                new MateriaPractica(nombreMateria, creditos,
                                        ProyectoFinal, laboratorios);
                        estudianteEncontrado.AgregarMateria(materia);
                    }
                    System.out.println("Materia agregada correctamente.");
                    break;
                case 3:
                    System.out.print("Ingrese matrícula del estudiante: ");
                    String matProm = scanner.nextLine();

                    EstudianteUniversitario estudianteProm = null;
                    for (EstudianteUniversitario e : estudiantes) {
                        if (e.getMatricula().equals(matProm)) {
                            estudianteProm = e;
                            break;
                        }
                    }
                    if (estudianteProm == null) {
                        System.out.println("Estudiante no encontrado.");
                    } else {
                        double promedio = estudianteProm.CalcularPromedio();
                        System.out.println("Promedio del estudiante: " + promedio);
                    }
                    break;
                case 4:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 4);
        scanner.close();
    }
            }