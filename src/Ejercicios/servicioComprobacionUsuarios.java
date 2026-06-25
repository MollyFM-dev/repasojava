package Ejercicios;

public class servicioComprobacionUsuarios {
    public void comprobarUsuarios(String nombre, int edad, String email, String descripcion)
            throws usuarioNoValidoException {
            if (edad < 0) {
                throw new usuarioNoValidoException("La edad no puede ser negativa");
            }
            if (edad < 18){
                throw new usuarioNoValidoException("Debes de ser mayor de edad");
            }
            if (email == null || email.contains("@")){
                throw new usuarioNoValidoException("El email es incorrecto");
            }
            if (descripcion == null || descripcion.length() < 10){
                throw new usuarioNoValidoException("Descripcion no valida");
            }
    }
}

