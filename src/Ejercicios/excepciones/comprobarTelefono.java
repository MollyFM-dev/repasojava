package Ejercicios.excepciones;

public class comprobarTelefono{
    public comprobarTelefono (String telefono) throws excepcionPersonalizada{
        if (telefono.charAt(0)!=6 || telefono.charAt(0) != 7 || telefono.charAt(0) !=9) {
            throw new excepcionPersonalizada("El numero debe empezar por 6,7 o 9");
        }
        if (telefono.length() > 9){
            throw new excepcionPersonalizada("El numero no puede ser mayor de 9 caracteres");
        }
        if (telefono.length() < 9){
            throw new excepcionPersonalizada("El numero debe tener 9 caracteres");
        }
    }
}
