package Ejercicios;

public class mainEmpleados {
    static void main() {
        comercial com1 = new comercial("Pepe",45,5000,400);
        repartidor rep1 = new repartidor("Jaime",27, 1500,"zona 2");
        repartidor rep2 = new repartidor("Jorge", 18, 700,"zona 3");

        com1.plus();
        rep1.plus();
        rep2.plus();

        System.out.println(com1);
        System.out.println(rep1);
        System.out.println(rep2);
    }
}
