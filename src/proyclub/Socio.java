package proyclub;

import proyclub.excepciones.*;

import java.util.ArrayList;

public class Socio {

    public enum Tipo { VIP, REGULAR }

    public final static double FONDOS_INICIALES_REGULARES = 50;
    public final static double FONDOS_INICIALES_VIP = 100;
    public final static double MONTO_MAXIMO_REGULARES = 1000;
    public final static double MONTO_MAXIMO_VIP = 5000;

    private String cedula;
    private String nombre;
    private double fondos;
    private Tipo tipoSubscripcion;
    private ArrayList<Factura> facturas;
    private ArrayList<String> autorizados;

    public Socio(String pCedula, String pNombre, Tipo pTipo) {
        cedula = pCedula;
        nombre = pNombre;
        tipoSubscripcion = pTipo;
        fondos = (tipoSubscripcion == Tipo.VIP) ? FONDOS_INICIALES_VIP : FONDOS_INICIALES_REGULARES;
        facturas = new ArrayList<>();
        autorizados = new ArrayList<>();
    }

    public String darNombre() { return nombre; }
    public String darCedula() { return cedula; }
    public double darFondos() { return fondos; }
    public Tipo darTipo() { return tipoSubscripcion; }
    public ArrayList<Factura> darFacturas() { return facturas; }
    public ArrayList<String> darAutorizados() { return autorizados; }

    private boolean existeAutorizado(String pNombreAutorizado) {
        return autorizados.contains(pNombreAutorizado);
    }

    private boolean tieneFacturaAsociada(String pNombreAutorizado) {
        for (Factura f : facturas) {
            if (f.darNombre().equals(pNombreAutorizado)) return true;
        }
        return false;
    }

    // Aumentar fondos: lanza excepción si excede el máximo
    public void aumentarFondos(double pFondos) throws MaxFondosExceededException {
        if (pFondos < 0) throw new IllegalArgumentException("El monto a aumentar debe ser positivo");
        double max = (tipoSubscripcion == Tipo.VIP) ? MONTO_MAXIMO_VIP : MONTO_MAXIMO_REGULARES;
        if (fondos + pFondos > max) {
            throw new MaxFondosExceededException("Se excedería el máximo de fondos permitido para este socio.");
        }
        fondos += pFondos;
    }

    // Registrar consumo: lanza excepción si no hay fondos suficientes
    public void registrarConsumo(String pNombre, String pConcepto, double pValor) throws FondosInsuficientesException {
        if (pValor <= 0) throw new IllegalArgumentException("El valor del consumo debe ser positivo.");
        if (pValor > fondos) {
            throw new FondosInsuficientesException("Fondos insuficientes para registrar el consumo.");
        }
        facturas.add(new Factura(pNombre, pConcepto, pValor));
    }

    public void agregarAutorizado(String pNombreAutorizado) throws AutorizadoExistenteException {
        if (pNombreAutorizado.equals(darNombre())) {
            throw new IllegalArgumentException("No puede agregarse el propio socio como autorizado.");
        }
        if (existeAutorizado(pNombreAutorizado)) {
            throw new AutorizadoExistenteException("El autorizado ya existe.");
        }
        autorizados.add(pNombreAutorizado);
    }

    public void eliminarAutorizado(String pNombreAutorizado) throws AutorizadoNoExisteException, AutorizadoConFacturaException {
        if (!existeAutorizado(pNombreAutorizado)) {
            throw new AutorizadoNoExisteException("El autorizado no existe.");
        }
        if (tieneFacturaAsociada(pNombreAutorizado)) {
            throw new AutorizadoConFacturaException("El autorizado tiene facturas asociadas.");
        }
        autorizados.remove(pNombreAutorizado);
    }

    public void pagarFactura(int pIndiceFactura) throws IndiceFacturaInvalidoException, FondosInsuficientesException {
        if (pIndiceFactura < 0 || pIndiceFactura >= facturas.size()) {
            throw new IndiceFacturaInvalidoException("Índice de factura inválido.");
        }
        Factura factura = facturas.get(pIndiceFactura);
        if (factura.darValor() > fondos) {
            throw new FondosInsuficientesException("Fondos insuficientes para pagar la factura.");
        }
        fondos -= factura.darValor();
        facturas.remove(pIndiceFactura);
    }

    @Override
    public String toString() {
        return cedula + " - " + nombre;
    }
}
