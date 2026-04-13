import java.util.Scanner;
public class punto1 {
}
void main() {
    Scanner teclado = new Scanner(System.in);

    IO.println("ingresar nota de la materia: ");
    double nota = teclado.nextDouble();

    if (nota == 10) {
        IO.println(" alumno sobresaliente ");
    } else if (nota >= 4) {
        IO.println(" alumno aprobado ");
    }else {
        IO.println(" alumno desaprobado ");
    }
teclado.close();
}