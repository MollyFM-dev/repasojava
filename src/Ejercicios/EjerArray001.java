package Ejercicios;

public class EjerArray001 {
    static void main() {
        String[] plan = {"cena romantica","Spa en pareja","Escape room","Cine + palomitas","picnic al atardecer"};
        String[] lugar = {"Restaurante","Hotel","Centro de ocio","Cine","Parque"};
        int[] precio = {60,120,45,30,25};
        Double[] Valoracion = {8.7,9.2,7.9,7.8,8.1};

        int mascaro = 0;
        for (int i = 0; i < precio.length;i++){
            if (precio[mascaro] < precio[i]){
                    mascaro = i;
            }
        }
        System.out.println("El plan mas caro es:" + plan[mascaro]+" en " + lugar[mascaro] + " con un precio de " + precio[mascaro] + " con valoracion " + Valoracion[mascaro]);

        double media = 0;
        for (double i : Valoracion){
            media += i;
        }
        media = media / Valoracion.length;
        System.out.println("La media de valoraciones es: " + media);

        boolean encontrado = false;
        for (int i = 0; i < precio.length;i++){
            if (precio[i] <= 50 && Valoracion[i] >= 8.0) {
                System.out.println("Plan " + plan[i]);
                System.out.println("Lugar " + lugar[i]);
                System.out.println("Precio " + precio[i]);
                System.out.println("Valoracion " + Valoracion[i]);
                encontrado = true;
            }
        }
        if (!encontrado){
            System.out.println("No hay un plan que cumpla las condiciones");
        }


    }

}
