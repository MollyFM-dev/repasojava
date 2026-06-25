package Ejercicios;

public class agua extends bebidas{
    private String origen;

    public agua(int id, double litros,double precio, String marca, String origen){
        super(id,litros,precio,marca);
        this.origen = origen;
    }
    public void setOrigen(String origen){
        this.origen=origen;
    }
    public String getOrigen(){
        return origen;
    }
    @Override
    public String toString(){
        return super.toString() + " origen: " + origen;
    }
}
