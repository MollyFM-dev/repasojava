package Ejercicios;

import java.util.Scanner;

public class ejer005 {
    static void main() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduzca los kilos de manzanas: ");
        int kilos_manzanas = teclado.nextInt();
        System.out.println("Introduzca los kilos de peras: ");
        int kilos_peras = teclado.nextInt();
        float precio_manzanas = (float) (kilos_manzanas * 2.36);
        float precio_peras = (float) (kilos_peras*1.35);
        float total = precio_peras + precio_manzanas;
        System.out.println("En total has ganado " + total +" euros");

    }
}
