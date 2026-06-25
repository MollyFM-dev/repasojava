package Ejercicios;

import java.util.ArrayList;

public class EjerArray003 {
    static void main() {
        int [] numeros = {1,2,3,4,5};
        int [] reves = new int[numeros.length];

        for (int i = (numeros.length - 1), j = 0; i >= 0; i--, j++){
            reves[j] = numeros[i];
            System.out.println(reves[j]);
        }
        for (int i : reves){
            System.out.println(reves[i]);
        }
    }
}
