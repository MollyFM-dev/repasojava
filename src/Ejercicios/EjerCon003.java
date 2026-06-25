package Ejercicios;

import java.util.Scanner;

public class EjerCon003 {
    static void main() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduzca su nota: ");
        int nota = teclado.nextInt();
        if (nota > 10) {
            System.out.println("Nota no valida");
        } else if (nota < 0) {
            System.out.println("Nota no valida");
        } else if (nota < 10 && nota > 8) {
            System.out.println("Su nota es Sobresaliente");
        }else if (nota < 8 && nota > 6){
            System.out.println("Su nota es Notable");
        } else if (nota == 6 || nota == 5) {
            System.out.println("Su nota es un Suficiente");
        }else {
            System.out.println("Su nota es Insuficiente");
        }
    }
}
