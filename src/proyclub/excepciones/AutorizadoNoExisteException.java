package proyclub.excepciones;

public class AutorizadoNoExisteException extends Exception {
    public AutorizadoNoExisteException(String mensaje) {
        super(mensaje);
    }
}
