package Ejercicios;

import java.lang.reflect.Method;
import java.util.Random;

public class revolver {
    private int posicionActual;
    private int posicionBala;

    Random random = new Random();
    int min = 1;
    int max = 6;

    public revolver(){
        this.posicionActual = min + random.nextInt(max - min +1);
        this.posicionBala = min + random.nextInt(max - min + 1);
    }
    public boolean disparar(){
        if(posicionBala == posicionActual){
            return true;
        }else {
            return false;
        }
    }
    public void siguienteBala(){
        posicionActual += 1;
        if (posicionActual > 6){
            posicionActual = 1;
        }
    }
    @Override
    public String toString(){
        return "Posicion actual: " + posicionActual + " Posicion de la bala: " + posicionBala;
    }
}
