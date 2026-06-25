package Ejercicios;

public class bombonRelleno extends bombon {
    private String relleno;
    public bombonRelleno(){
        super();
        this.relleno = "sin relleno";
    }
    public bombonRelleno(String nombre, double precio, String relleno){
        super(nombre,precio);
        this.relleno = relleno;
    }
    @Override
    public String toString(){
        return "Bombon relleno: " + getNombre() + " - " + getPrecio() + " € " + " relleno: " + relleno;
    }
}
