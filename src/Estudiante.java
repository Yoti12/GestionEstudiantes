public class Estudiante {

    private String nombre;
    private String id;

    public Estudiante (String nombre, String ID) {
        this.nombre = nombre;
        this.id = ID;
    }
    public String getNombre() {
        return nombre;
    }
    public String getID() {
        return id;
    }
    @Override
    public String toString() {
        return "Estudiante{" + "nombre=" + nombre + ", id=" + id + '}';
    }


}
