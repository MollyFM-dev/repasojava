package Ejercicios;

public class jugador {
    private int id;
    private String nombre;
    private boolean vivo;

    public jugador (int id, String nombre, boolean vivo){
        this.id = id;
        this.nombre = nombre;
        this.vivo = vivo;
    }

    public void disparar(revolver r){
        System.out.println(nombre + " se apunta con la pistola");
        if (r.disparar()){
            System.out.println(nombre + " ha muerto");
             this.vivo = false;
        }else{
            System.out.println(nombre+ " sigue vivo");
        }

    }
    public boolean getVivo(){
        return vivo;
    }
}
