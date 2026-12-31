    import java.util.Scanner;
public class Materias{
    private String nombre;
    private int creditos;
    private boolean aprobada;

public Materias (String nombre, int creditos, boolean aprobada){
    this.nombre = nombre;
    if(creditos<1){
        this.creditos=1;
    }
    else{
        this.creditos=creditos;
    }
    this.aprobada=aprobada;
}    

public void aprobada(){
    this.aprobada=true;
}
public void mostrarResumen(){
    String estado = this.aprobada ? "aprobada":"pendiente";
    System.out.println("Materia: "+this.nombre);
    System.out.println("creditos: "+this.creditos);
    System.out.println("Estado: "+estado);
}
public static void main(String[] args) {
    String nombre;
    int creditos;
  Scanner leer=new Scanner(System.in);  
    System.out.println("Agrega datos del alumno:");
    System.out.println("nombre: ");
    nombre=leer.next();
    System.out.println("creditos: ");
    creditos=leer.nextInt();
    Materias materia=new Materias(nombre, creditos, false);
materia.aprobada();
materia.mostrarResumen();
}
}