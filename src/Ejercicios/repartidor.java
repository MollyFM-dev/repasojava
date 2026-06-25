package Ejercicios;

public class repartidor extends empleado{
    private String zona;
    public repartidor(String nombre,int edad,double salario,String zona){
        super(nombre, edad, salario);
        this.zona = zona;
    }
    public void setZona(String zona){
        this.zona = zona;
    }
    public String getZona(){
        return zona;
    }
    public void plus(){
        if (getEdad() < 25 && zona == "zona 3"){
            setSalario(getSalario()+plus);
        }
    }

    @Override
    public String toString(){
        return super.toString() + " zona: " + zona;
    }
}
