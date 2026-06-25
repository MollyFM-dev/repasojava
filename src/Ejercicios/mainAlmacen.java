package Ejercicios;

public class mainAlmacen {
    static void main() {
        bebidas b1 = new bebidas(1,1,4,"beboda");
        bebidaAzucarada ba1= new bebidaAzucarada(2,0.75, 1.50,"Coscacola",10,true);
        agua a1 = new agua(3,1,1,"Bepolla","Zaragoza");
        almacen almacen = new almacen();



        almacen.agregarBebida(b1);
        almacen.agregarBebida(ba1);
        almacen.agregarBebida(a1);

        almacen.calcularTotal();

        almacen.mostrarInformacion();

        almacen.eliminarProducto(2);



        almacen.mostrarInformacion();
    }
}
