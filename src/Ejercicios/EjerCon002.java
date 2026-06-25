package Ejercicios;

import java.util.Scanner;

public class EjerCon002 {
    static void main() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduzca dos numeros: ");
        int num1 = teclado.nextInt();
        int num2 = teclado.nextInt();
        if (num1 > num2){
            System.out.println(num1 + " es mayor que "+ num2);
        } else if (num2 > num1) {
            System.out.println(num2 + " es mayor que " + num1);

        }else {
            System.out.println("Los numeros son iguales");
        }
    }
}
