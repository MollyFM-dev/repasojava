package Ejercicios;

import java.util.ArrayList;

public class EjerArray002 {
    static void main() {
        int [] num1 = {9,9,2,1,1,7,6,3,1};
        int [] num2 = {1,9,2,4,5,7,6,2,4};
        int [] num3 = {9,5,1,5,1,9,1,3,2};

        ArrayList<Integer> resultado = new ArrayList<Integer>();
        int acarreo = 0;
        int suma = 0;
        for (int i = num1.length -1; i >= 0; i--){
            suma = num1[i] + num2[i] + num3[i] + acarreo;
            if (suma >= 10){
                acarreo = suma / 10;
            }else {
                acarreo = 0;
            }
           resultado.add(suma % 10);
        }
        System.out.println(resultado.reversed());
    }
}
