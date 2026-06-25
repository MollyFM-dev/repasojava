package Ejercicios;

public class empleado {
    private String nombre;
    private Integer edad;
    private double salario;

    public final double plus = 300;


    public empleado (String nombre, int edad, double salario){
        this.nombre=nombre;
        this.edad = edad;
        this.salario = salario;
    }

    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public String getNombre(){
        return nombre;
    }
    public void setEdad(int edad){
        this.edad = edad;
    }
    public int getEdad(){
        return edad;
    }
    public void setSalario(double salario){
        this.salario = salario;
    }
    public double getSalario(){
        return salario;
    }

    @Override
    public String toString(){
        return "Empleado: " + nombre + " edad: " + edad + " con un salario de " + salario;
    }

}
