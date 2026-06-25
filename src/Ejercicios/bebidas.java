package Ejercicios;

public class bebidas {
    private int id;
    private double litros;
    private double precio;
    private String marca;

    public bebidas(int id, double litros, double precio, String marca){
        this.id = id;
        this.litros = litros;
        this.precio = precio;
        this.marca = marca;
    }
    public void setId(int id){
        this.id = id;
    }
    public int getId(){
        return id;
    }
    public void setLitros(double litros){
        this.litros = litros;
    }
    public double getLitros(){
        return litros;
    }
    public void setPrecio(double precio){
        this.precio = precio;
    }
    public double getPrecio(){
        return precio;
    }
    public void setMarca(String marca){
        this.marca = marca;
    }
    public String getMarca(){
        return marca;
    }
    @Override
    public String toString(){
        return "La bebida: " + id + " litros: " +litros+" precio: "+precio+" marca: "+marca;
    }
}
