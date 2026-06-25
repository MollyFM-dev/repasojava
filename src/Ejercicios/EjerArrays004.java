package Ejercicios;

import com.sun.source.tree.ArrayAccessTree;

import java.util.ArrayList;
import java.util.Scanner;

public class EjerArrays004 {
    static void main() {
        Scanner teclado = new Scanner(System.in);

        String[] array = {"A","B","C","D","E","F","G","H","I","J","K","L","M","N","Ñ","O","P","Q","R","S","T","U","V","W","X","Y","Z"};
        ArrayList<String> almacen = new ArrayList<>();
        String texto = "";

        int in = 0;
        while (true) {
            in = teclado.nextInt();
            if (in == -1){
                break;
            }
            if (in > 27) {
                System.out.println("Error inserte otro numero");
            }else{
                System.out.println(array[in]);
                almacen.add(array[in]);

            }

        }
        for (String text : almacen){
            texto += text;
        }
        System.out.println(texto);
    }
}

