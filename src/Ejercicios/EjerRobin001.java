package Ejercicios;

public class EjerRobin001 {
    static void main() {
        int[] numeros = {2,3,4,5,6,7,8};
        int suma = 0;
        for (int i = 0; i < numeros.length; i++){
            if (numeros[i] % 2 == 0) {
                suma = numeros[i] + suma;
            }
        }
        System.out.println(suma);
    }
}
