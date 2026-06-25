package Ejercicios.excepciones;

public class excepcionPersonalizada extends Exception{

    public excepcionPersonalizada(String message) {
        super(message);
    }
    @Override
    public String getMessage(){
        return super.getMessage();
    }
}
