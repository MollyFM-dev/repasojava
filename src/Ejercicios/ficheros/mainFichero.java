package Ejercicios.ficheros;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class mainFichero {
    static void main() {

        try(BufferedReader contenido = new BufferedReader(new FileReader("/Volumes/DATA/CursoKotlin/RepasoExamen/Java/src/Ejercicios/ficheros/cartaAgradecimientos.rtf"));
            Scanner teclado = new Scanner(System.in);){

            System.out.println("Nombre,apellido,posicion,jefe");

            String nombre, apellido,posicion,jefe;
            nombre = teclado.next();
            apellido = teclado.next();
            posicion = teclado.next();
            jefe = teclado.next();

            String linea = "";



            while ((linea = contenido.readLine()) != null){

                linea = linea.replace("$nombre", nombre);
                linea = linea.replace("$apellido", apellido);
                linea = linea.replace("$posicion", posicion);
                linea = linea.replace("$jefe", jefe);

                System.out.println(linea);

            }

        }catch (IOException e){
            System.err.println("Error en  la lectura " + e.getMessage());
        }
    }
}
