public class Alumno {
    private String nombre;
    private String carrera;
    private int semestre;

    public Alumno(String nombre, String carrera, int semestre) {
        this.nombre = nombre;
        this.carrera = carrera;
        this.semestre = semestre;
    }

    public void presentarse() {
        System.out.println("Hola, soy " + nombre + " de " + carrera + " (semestre " + semestre + ").");
    }

    public static void main(String[] args) {
        Alumno a1 = new Alumno("Julio", "Ingeniería en Sistemas Computacionales", 2);
        a1.presentarse();
    }
}