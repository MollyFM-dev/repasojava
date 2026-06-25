package Ejercicios;

import java.util.ArrayList;

public class cajaBombones {
    private String nombre;
    private ArrayList<bombon> bombones;
    private bombonRelleno bombonEspecial;

    public cajaBombones(){
        this.nombre = "";
        this.bombones = new ArrayList<>();
        this.bombonEspecial = null;
    }
    public cajaBombones(String banana){
        this.nombre = banana;
        this.bombones = new ArrayList<>();
        this.bombonEspecial = null;
    }
    public void addBombon (bombon b){
        bombones.add(b);
    }
    public void setBombonEspecial(bombonRelleno b){
        this.bombonEspecial = b;
    }
    public double precioTotal(){
       double total = 0;
       for(bombon b : bombones){
           total += b.getPrecio();
       }
       if (bombonEspecial != null){
           total += bombonEspecial.getPrecio();
       }
       return total;
    }
    public void mostrarContenido(){
        System.out.println("Caja: " + nombre);
        System.out.println("Bombones normales: ");
        for (bombon b : bombones){
            System.out.println("- "+ b.getNombre() + " - " + b.getPrecio() + "€");
        }
        System.out.println("Bombon especial: ");
        if (bombonEspecial != null){
            System.out.println("- "+bombonEspecial);
        }else{
            System.out.println("No hay bombon especial");
        }
    }
}
