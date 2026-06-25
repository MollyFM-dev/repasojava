package Ejercicios;

public class mainAppCitas {
    static void main() {
        servicioComprobacionUsuarios servicio = new servicioComprobacionUsuarios();
        try {
            servicio.comprobarUsuarios("Rafa", 22, "rafita@gmail.com", "Soy un buen muchacho de campo");
        } catch (usuarioNoValidoException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            servicio.comprobarUsuarios("Surmano", 16,"Elsurmanito@gmail.com","Soy un chico muy humilde y sensato");
        }catch (usuarioNoValidoException e){
            System.out.println("Error: "+ e.getMessage());
        }
        try {
            servicio.comprobarUsuarios("Juan",30,"Juan23gmail.com","Trabajador emprendedor y comprador de bitcoins");
        }catch (usuarioNoValidoException e){
            System.out.println("Error: "+ e.getMessage());
        }
    }
}

