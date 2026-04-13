package org.example;

import java.util.Scanner;

public class punto6 {
    void main() {
        Scanner teclado = new Scanner(System.in);

        int cantiEquilateros = 0;
        int cantiIsoceles = 0;
        int cantEscalenos = 0;
        System.out.print("¿que cantidad de triangulos hay que identificar?: ");
        int n =
                teclado.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("\ntriangulo numero " + i);

            System.out.print("ingresar el lado 1: ");
            double l1 =
                    teclado.nextDouble();
            System.out.print("ingresar el lado 2: ");
            double l2 =
                    teclado.nextDouble();
            System.out.print("ingresar el lado 3: ");
            double l3 =
                    teclado.nextDouble();
            if (l1 == l2 && l1 == l3) {
                System.out.println("el triangulo es equilatero ");
                cantiEquilateros++;
            } else if (l1 == l2 || l1 == l3 || l2 == l3) {
                System.out.println("el triangulo es Isosceles");
                cantiIsoceles++;
            } else {
                System.out.println("el triamgulo es escaleno");
                cantEscalenos++;
            }
        }

        System.out.println("cantidad de triangulos de cada tipo ");
        System.out.println("cantidad de equilateros: " + cantiEquilateros);
        System.out.println("cantidad de isosceles: " + cantiIsoceles);
        System.out.println("cantidad de escalenos: " + cantEscalenos);

        System.out.print("el triangulo de menos cantidad es: ");

        if (cantiEquilateros < cantiIsoceles && cantiEquilateros < cantEscalenos) {
            System.out.println("el triangulo es equilatero");
        } else if (cantiIsoceles < cantEscalenos) {
            System.out.println("el triangulo es isoceles");
        } else {
            System.out.println("el triangulo es escaleno");
        }
        teclado.close();
    }
}