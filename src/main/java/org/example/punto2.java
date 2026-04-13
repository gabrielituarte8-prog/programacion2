import javax.swing.*;
import java.util.Scanner;

public class punto2 {

}
    void main() {
    Scanner teclado = new Scanner(System.in);

    System.out.print("ingresar nota del primer parcial: ");
    double parcial1 = teclado.nextDouble();

    System.out.print("ingresar nota del segundo parcial: ");
    double parcial2 = teclado.nextDouble();

    System.out.print("ingresar nota del tercer parcial: ");
    double parcial3 = teclado.nextDouble();

    double promedio = (parcial1 + parcial2 + parcial3 / 3);
    System.out.print(" el promedio del alumno es de: " + promedio);

    if (promedio >= 8){
        System.out.print(" el alumno promociono la materia ");
    }else {
        System.out.print(" el alumno no promociono la materia ");
    }
    teclado.close();
}
