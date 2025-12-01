import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Scanner;

public class Main {


    public static void agregaEstudiante(Scanner sc) {
        System.out.println("Ingresa el nombre del estudiante");
        String nombre = sc.nextLine();

        System.out.println("Ingresa el id del estudiante");
        String id = sc.nextLine();
        Estudiante estudiante = new Estudiante(nombre, id);
        listaEstudiante.add(estudiante);

        System.out.println("Estudiante agregado con exito");
    }

    public static void mostrarEstudiante() {
        if (listaEstudiante.isEmpty()) {
            System.out.println("No hay Estudiantes Registrados");
            return;
        }
        System.out.println("\n LISTA DE ESTUDIANTES");
        for (Estudiante e : listaEstudiante) {
            System.out.println(e);
        }
    }

    public static void buscarEstudiante(Scanner sc) {
        System.out.println("Buscar por nombre o ID");
        String busqueda = sc.nextLine();

        for(Estudiante e : listaEstudiante){
            if (e.getNombre().equalsIgnoreCase(busqueda) || e.getID().equalsIgnoreCase(busqueda)){
                System.out.println("Encontrado: " + e);
                return;
            }
        }
        System.out.println("Estudiante no encontrado");
    }

    public static void eliminarEstudiante(Scanner sc) {
        System.out.println("Ingresa el nombre o ID del estudiante a eliminar");
        String nombre = sc.nextLine();

        for(Estudiante e : listaEstudiante){
            if (e.getNombre().equalsIgnoreCase(nombre)){
                listaEstudiante.remove(e);
                System.out.println("Estudiante eliminado.");
                break;
            }
        }
    }

    public static void registrarMateria(Scanner sc){
        System.out.println("Ingresa el nombre de la materia");
        String nombre = sc.nextLine();
        if(catalogoMaterias.contains(nombre)){
            System.out.println("Esta materia ya existe.");
        } else {
            catalogoMaterias.add(nombre);
            registrarCalificaciones.put(nombre, new ArrayList<>());
            System.out.println("Materia registrada con éxito.");
        }
    }

    public static void verificarMateria(Scanner sc){
        if(catalogoMaterias.size() == 0){
            System.out.println("No hay materias registradas en el sistema.");
            return;
        }
        System.out.print("Ingrese el nombre de la materia a buscar: ");
        String nombre = sc.nextLine();

        if(catalogoMaterias.contains(nombre)){
            System.out.println("La materia " + nombre + " SÍ existe en el catálogo.");
        } else {
            System.out.println("La materia NO se encuentra registrada.");
        }
    }

    public static void contarMateria(){
        int total = catalogoMaterias.size();
        System.out.println("Actualmente hay " + total + " materias registradas.");
    }

    public static void agregarCalificacion(Scanner sc){
        System.out.print("Ingrese el nombre de la Materia: ");
        String nombre = sc.nextLine();

        if(registrarCalificaciones.containsKey(nombre)){
            System.out.print("Ingrese la calificación: ");
            try {
                double nota = Double.parseDouble(sc.nextLine());
                registrarCalificaciones.get(nombre).add(nota);
                System.out.println("Calificación agregada con éxito a " + nombre);
            } catch (NumberFormatException e) {
                System.out.println("Error: Debes ingresar un número válido.");
            }
        } else {
            System.out.println("Error: La materia no existe. Regístrala primero.");
        }
    }

    public static void calcularPromedio(Scanner sc){
        System.out.println("--- CALCULAR PROMEDIO ---");
        System.out.print("Ingrese el nombre de la materia para calcular promedio: ");
        String nombre = sc.nextLine();

        if(registrarCalificaciones.containsKey(nombre)){
            ArrayList<Double> notas = registrarCalificaciones.get(nombre);

            if(notas.size() > 0){
                double suma = 0;
                for(double nota : notas){
                    suma += nota;
                }
                double promedio = suma / notas.size();
                System.out.println("El promedio de " + nombre + " es: " + promedio);
            } else {
                System.out.println("La materia existe, pero aún no tiene calificaciones.");
            }
        } else {
            System.out.println("La materia no existe.");
        }
    }

    //Creacion de Listas
    private static ArrayList<Estudiante> listaEstudiante = new ArrayList<>();
    private static HashSet<String> catalogoMaterias = new HashSet<>();
    private static HashMap<String, ArrayList<Double>> registrarCalificaciones = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        do {
            System.out.println("\n=======================");
            System.out.println("1. Agregar estudiante");
            System.out.println("2. Mostrar estudiantes");
            System.out.println("3. Buscar estudiante");
            System.out.println("4. Eliminar estudiante");
            System.out.println("5. Registrar Materia");
            System.out.println("6. Verificar Materia");
            System.out.println("7. Contar Materia");
            System.out.println("8. Agregar Calificacion");
            System.out.println("9. Calcular Promedio");
            System.out.println("0. Salir");
            System.out.print("SELECCIONE UNA OPCION: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingrese un número válido.");
                opcion = -1;
            }

            switch (opcion){
                case 1 -> agregaEstudiante(sc);
                case 2 -> mostrarEstudiante();
                case 3 -> buscarEstudiante(sc);
                case 4 -> eliminarEstudiante(sc);
                case 5 -> registrarMateria(sc);
                case 6 -> verificarMateria(sc);
                case 7 -> contarMateria();
                case 8 -> agregarCalificacion(sc);
                case 9 -> calcularPromedio(sc);
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }
}