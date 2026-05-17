import java.util.*;

public class Main {
    public static void main(String[] args) {

        try {

            Estudiante e1 = new Estudiante("Ana", 20, 9.5);
            e1.mostrarDatos();
        } catch (EdadInvalidaException e) {

            System.out.println(e.getMessage());
        }
        try {
            Estudiante e2 = new Estudiante("Carlos", 150, 8.7);
            e2.mostrarDatos();
        } catch (EdadInvalidaException e) {

            System.out.println(e.getMessage());
        }try {

            Estudiante e3 = new Estudiante("Maria", 22, 9.0);
            e3.mostrarDatos();

        } catch (EdadInvalidaException e) {

            System.out.println(e.getMessage());
        }
    }
}
