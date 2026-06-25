package Ejercicios;

import java.util.ArrayList;

public class almacen {
    private bebidas[][] estanteria;

    public almacen(int filas, int columnas){
        this.estanteria = new bebidas[filas][columnas];
    }
    public almacen(){
        this.estanteria = new bebidas[5][5];
    }

    public void agregarBebida(bebidas b){
        boolean encontrado = false;
        for(int i = 0; i < estanteria.length && !encontrado; i++){
            for (int j = 0; j < estanteria[0].length && !encontrado; j++){
                if (estanteria[i][j] == null){
                    estanteria[i][j] = b;
                    encontrado= true;
                }
            }
        }
        if (encontrado = true){
            System.out.println("Bebida añadida");
        }else{
            System.out.println("No se ha podido añadir la bebida");
        }
    }
    public void eliminarProducto(int id){
        boolean encontrado = false;
        for (int i = 0; i < estanteria.length && !encontrado;i++){
            for (int j = 0; j < estanteria[0].length && !encontrado; j++){
                if (estanteria[i][j] != null){
                    if (estanteria[i][j].getId() == id){
                        estanteria[i][j] = null;
                        encontrado = true;
                    }
                }
            }
        }
        if (encontrado = true){
            System.out.println("Bebida eliminada");
        }else{
            System.out.println("No se ha encontrado ninguna bebida");
        }
    }
    public void calcularTotal(){
        double total = 0;
        for (int i = 0; i < estanteria.length; i++){
            for (int j = 0; j < estanteria[0].length; j++){
                if (estanteria[i][j] != null){
                    total = total + estanteria[i][j].getPrecio();
                }
            }
        }
        System.out.println("Precio total: " + total);
    }
    public double calcularMarca(String marca) {
        double total = 0;
        boolean encontrado = false;
        for (int i = 0; i < estanteria.length && !encontrado; i++) {
            for (int j = 0; j < estanteria[0].length && !encontrado; j++) {
                if (estanteria[i][j] != null) {
                    if (estanteria[i][j].getMarca() == marca) {
                        total = total + estanteria[i][j].getPrecio();
                        encontrado = true;
                    }
                }
            }
        }
        return total;
    }
    public void mostrarInformacion(){
        for (int i = 0; i < estanteria.length ; i++) {
            for (int j = 0; j < estanteria[0].length; j++) {
                if (estanteria[i][j] != null) {
                    System.out.println(estanteria[i][j].toString());
                    }
                }
            }
        }
    }

