
import java.util.Scanner;
public class punto3 {
}
void main() {

    Scanner teclado = new Scanner(System.in);

    System.out.print("ingresar un numero entero positivo (del 1 hasta el 99): ");
    int numero = teclado.nextInt();

    if (numero > 0 && numero < 100) {
        if (numero < 10){

    System.out.print("el numero tiene un solo digito");
        }else {
            System.out.print("el numero tiene dos digitos");
        }
    }
}