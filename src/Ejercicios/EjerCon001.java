package Ejercicios;

import java.util.Scanner;

public class EjerCon001 {
    static void main() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduzca un numero");
        int numero = teclado.nextInt();
        if (numero == 0){
            System.out.println("El numero es 0");
        } else if (numero > 0) {
            System.out.println("El numero es positivo");

        }else {
            System.out.println("El numero es negativo");
        }
    }
}
