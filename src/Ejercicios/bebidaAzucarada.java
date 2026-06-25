package Ejercicios;

public class bebidaAzucarada extends bebidas{
    private int porcentaje;
    private boolean promocion;

    public bebidaAzucarada(int id, double litros, double precio, String marca, int porcentaje,boolean promocion){
        super(id, litros, precio, marca);
        this.porcentaje = porcentaje;
        this.promocion = promocion;
    }

    public void descuento(){
        if (promocion == true){
            setPrecio(getPrecio() * 0.9);
        }
    }
    public void setPorcentaje(int porcentaje){
        this.porcentaje = porcentaje;
    }
    public int getPorcentaje(){
        return porcentaje;
    }
    public void setPromocion(boolean promocion){
        this.promocion = promocion;
    }
    public boolean getPromocion(){
        return promocion;
    }
    @Override
    public String toString(){
        return super.toString()+ " porcentaje de azucar: " + porcentaje + " tiene promocion: "+ promocion;
    }
}
