package Ejercicios.excepciones;

import java.util.Scanner;

public class mainExcepcion {
    static void main() {
        Scanner s = new Scanner(System.in);
        System.out.println("Introduce el telefono: ");
        String telefono = s.next();
        try {
            new comprobarTelefono(telefono);
        }catch (excepcionPersonalizada e){
            System.out.println("Error");
            System.out.println(e.getMessage());
        }

    }
}
