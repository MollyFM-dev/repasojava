package Ejercicios;

import java.util.Scanner;

public class ejer004 {
    static void main() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduzca 3 numeros");
        int primero = teclado.nextInt();
        int segundo = teclado.nextInt();
        int tercero = teclado.nextInt();
        int media = (primero + segundo + tercero)/3;
        System.out.println("La media es: " + media);
    }
}
