package Ejercicios;

public class mainCuenta {
    public static void main() {
        Cuenta cuenta1 = new Cuenta("Alberto", 2000.0);
        Cuenta cuenta2 = new Cuenta("Maria", 200.0);
        Cuenta cuenta3 = new Cuenta("Pepito", 400.0);
        Cuenta cuenta4 = new Cuenta("",1321312);

        cuenta2.ingresar(400.0);
        cuenta1.retirar(4000.0);

        System.out.println(cuenta1);
        System.out.println(cuenta2);
        System.out.println(cuenta3);
        System.out.println(cuenta4);
    }
}
