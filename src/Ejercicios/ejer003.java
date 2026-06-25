package Ejercicios;

import java.util.Scanner;

public class ejer003 {
    static void main() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduzca el año actual: ");
        int actual = teclado.nextInt();
        System.out.println("Introduzca su año de nacimiento: ");
        int nacimiento = teclado.nextInt();
        System.out.println("Su edad es "+ (actual - nacimiento));
    }
}
