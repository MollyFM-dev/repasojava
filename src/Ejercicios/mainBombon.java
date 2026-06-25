package Ejercicios;

public class mainBombon {
    static void main() {
        bombon bombonNormal = new bombon("Bombon de chocolate", 3.0);
        bombon otroBombon = new bombon("Bombon blanco", 2.50);
        bombonRelleno bombonEspecial = new bombonRelleno("Bombon premium",2.95,"Caramelo");
        cajaBombones caja = new cajaBombones("Caja San Valentin");

        caja.addBombon(bombonNormal);
        caja.addBombon(otroBombon);
        caja.setBombonEspecial(bombonEspecial);

        caja.mostrarContenido();
        System.out.println("Precio total de la caja: "+caja.precioTotal()+" €");
    }
}
