package Ejercicios;

import java.util.Scanner;

public class ejer002 {
    static void main() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduzca su edad: ");
        int edad = teclado.nextInt();
        System.out.println("El año que viene tendras "+ (edad+1));
    }
}
