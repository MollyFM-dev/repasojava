package Ejercicios;

public class bombon {
    private String nombre;
    private double precio;

    public bombon(String nombre, double precio){
        this.nombre = nombre;
        this.precio = precio;
    }
    public bombon(){
        this.nombre = "Bombon de prueba";
        this.precio = 1.0;
    }
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio(){
        return precio;
    }
    public void setPrecio(double precio){
        this.precio = precio;
    }
}


