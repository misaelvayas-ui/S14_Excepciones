package proyclub.excepciones;

public class SocioYaExisteException extends Exception{
    public SocioYaExisteException(String mensaje) {
        super(mensaje);
    }
}
