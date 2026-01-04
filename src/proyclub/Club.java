package proyclub;

import proyclub.excepciones.*;

import java.util.ArrayList;

public class Club {

    public final static int MAXIMO_VIP = 3;
    private ArrayList<Socio> socios;

    public Club() {
        socios = new ArrayList<>();
    }

    public ArrayList<Socio> darSocios() { return socios; }

    public void afiliarSocio(String pCedula, String pNombre, Socio.Tipo pTipo)
            throws SocioYaExisteException, MaxVIPException {

        if (buscarSocio(pCedula) != null) {
            throw new SocioYaExisteException("El socio ya existe con la cédula: " + pCedula);
        }
        if (pTipo == Socio.Tipo.VIP && contarSociosVIP() >= MAXIMO_VIP) {
            throw new MaxVIPException("No se pueden afiliar más socios VIP en este momento.");
        }
        socios.add(new Socio(pCedula, pNombre, pTipo));
    }

    public Socio buscarSocio(String pCedulaSocio) {
        for (Socio s : socios) {
            if (s.darCedula().equals(pCedulaSocio)) return s;
        }
        return null;
    }

    public int contarSociosVIP() {
        int conteo = 0;
        for (Socio s : socios) {
            if (s.darTipo() == Socio.Tipo.VIP) conteo++;
        }
        return conteo;
    }

    public ArrayList<String> darAutorizadosSocio(String pCedulaSocio) throws SocioNoExisteException {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) throw new SocioNoExisteException("No existe socio con cédula: " + pCedulaSocio);
        ArrayList<String> autorizados = new ArrayList<>();
        autorizados.add(s.darNombre());
        autorizados.addAll(s.darAutorizados());
        return autorizados;
    }

    public void agregarAutorizadoSocio(String pCedulaSocio, String pNombreAutorizado)
            throws SocioNoExisteException, AutorizadoExistenteException {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) throw new SocioNoExisteException("No existe socio con cédula: " + pCedulaSocio);
        s.agregarAutorizado(pNombreAutorizado);
    }

    public void eliminarAutorizadoSocio(String pCedulaSocio, String pNombreAutorizado)
            throws SocioNoExisteException, AutorizadoNoExisteException, AutorizadoConFacturaException {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) throw new SocioNoExisteException("No existe socio con cédula: " + pCedulaSocio);
        s.eliminarAutorizado(pNombreAutorizado);
    }

    public void registrarConsumo(String pCedulaSocio, String pNombreCliente, String pConcepto, double pValor)
            throws SocioNoExisteException, FondosInsuficientesException {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) throw new SocioNoExisteException("No existe socio con cédula: " + pCedulaSocio);
        s.registrarConsumo(pNombreCliente, pConcepto, pValor);
    }

    public ArrayList<Factura> darFacturasSocio(String pCedulaSocio) throws SocioNoExisteException {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) throw new SocioNoExisteException("No existe socio con cédula: " + pCedulaSocio);
        return s.darFacturas();
    }

    public void pagarFacturaSocio(String pCedulaSocio, int pFacturaIndice)
            throws SocioNoExisteException, IndiceFacturaInvalidoException, FondosInsuficientesException {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) throw new SocioNoExisteException("No existe socio con cédula: " + pCedulaSocio);
        s.pagarFactura(pFacturaIndice);
    }

    public void aumentarFondosSocio(String pCedulaSocio, double pValor)
            throws SocioNoExisteException, MaxFondosExceededException {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) throw new SocioNoExisteException("No existe socio con cédula: " + pCedulaSocio);
        s.aumentarFondos(pValor);
    }

    public double calcularTotalConsumosSocio(String pCedulaSocio) throws SocioNoExisteException {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) throw new SocioNoExisteException("No existe socio con cédula: " + pCedulaSocio);
        double total = 0;
        for (Factura f : s.darFacturas()) total += f.darValor();
        return total;
    }

    public boolean sePuedeEliminarSocio(String pCedulaSocio) throws SocioNoExisteException {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) throw new SocioNoExisteException("No existe socio con cédula: " + pCedulaSocio);
        if (s.darTipo() == Socio.Tipo.VIP) return false;
        if (s.darFacturas().size() > 0) return false;
        if (s.darAutorizados().size() > 1) return false;
        return true;
    }
}
