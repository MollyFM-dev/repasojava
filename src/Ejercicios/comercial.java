package Ejercicios;

public class comercial extends empleado{
    private double comision;

    public comercial(String nombre, int edad, double salario, double comision){
        super(nombre, edad, salario);
        this.comision = comision;
    }
    public void setComision(double comision){
        this.comision = comision;
    }
    public double getComision(){
        return comision;
    }
    public void plus(){
        if(getEdad() > 30 && comision > 200 ){
            setSalario(getSalario()+plus);
        }
    }

    @Override
    public String toString(){
        return super.toString()+ " con una comision de " + comision;
    }

}
