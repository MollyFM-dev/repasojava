package Ejercicios;

import java.util.ArrayList;

public class juego {
    private ArrayList<jugador> jugadores;
    private revolver revolver;

    public juego(jugador jugador, revolver revolver){
        this.jugadores = new ArrayList<jugador>();
        this.revolver = revolver;
    }

    public boolean finJuego(){
        for (int i = 0; i < jugadores.size();i++){
            if (!jugadores.get(i).getVivo()){
                return true;
            }
        }
        return false;
    }



}
