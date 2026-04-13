import java.util.Scanner;

public class punto5 {
}
void main() {
    Scanner teclado = new Scanner(System.in);
    System.out.println("ingresar valores de la coordenada de su punto en el plano para saber en que cuadrante se encuentra ");

    System.out.print("ingresar el valor de X: ");
    int X =
    teclado.nextInt();

    System.out.print("ingresar el valor de Y: ");
    int Y =
    teclado.nextInt();

    if (X > 0 && Y > 0){
        System.out.print("los valores del punto se encuentra en el primer cuadrante");
    } else if(X < 0 && Y >0) {
        System.out.print("los valores del punto se encuentra en el segundo cuadrante");
    } else if (X > 0 && Y < 0) {
        System.out.print("los valores del punto se encuentran en el tercer cuadrante");
    } else if (X < 0 && Y < 0) {
        System.out.print("los valores del punto se encunetran en el cuarto cuadrante");
    }
teclado.close();
}