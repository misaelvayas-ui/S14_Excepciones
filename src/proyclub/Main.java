package proyclub;

import proyclub.Socio.Tipo;
import proyclub.excepciones.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int op;
        Club c = new Club();

        do{
            System.out.println("\n========== MENÚ CLUB SOCIAL ==========");
            System.out.println("1. Afiliar un socio al club.");
            System.out.println("2. Registrar una persona autorizada por un socio.");
            System.out.println("3. Pagar una factura.");
            System.out.println("4. Registrar un consumo en la cuenta de un socio");
            System.out.println("5. Aumentar fondos de la cuenta de un socio");
            System.out.println("6. Salir");
            System.out.println("======================================");
            System.out.print("Ingrese una opcion: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op){
                case 1:{
                    // Afiliar un socio al club
                    System.out.println("\n--- AFILIAR SOCIO ---");
                    System.out.print("Ingrese la cédula del socio: ");
                    String cedula = sc.nextLine();

                    System.out.print("Ingrese el nombre del socio: ");
                    String nombre = sc.nextLine();

                    System.out.print("Ingrese el tipo de socio (1=VIP, 2=REGULAR): ");
                    int tipoOpcion = Integer.parseInt(sc.nextLine());

                    Tipo tipo;
                    if(tipoOpcion == 1) {
                        tipo = Tipo.VIP;
                    } else {
                        tipo = Tipo.REGULAR;
                    }

                    try {
                        c.afiliarSocio(cedula, nombre, tipo);
                        System.out.println("Socio afiliado exitosamente");
                    } catch (SocioYaExisteException | MaxVIPException e) {
                        System.out.println("Error al afiliar socio: " + e.getMessage());
                    }

                }break;

                case 2:{
                    // Registrar una persona autorizada por un socio
                    System.out.println("\n--- REGISTRAR AUTORIZADO ---");
                    System.out.print("Ingrese la cédula del socio: ");
                    String cedula = sc.nextLine();

                    System.out.print("Ingrese el nombre del autorizado: ");
                    String nombreAutorizado = sc.nextLine();

                    try {
                        c.agregarAutorizadoSocio(cedula, nombreAutorizado);
                        System.out.println("Autorizado agregado exitosamente");
                    } catch (SocioNoExisteException | AutorizadoExistenteException e) {
                        System.out.println("Error al agregar autorizado: " + e.getMessage());
                    }

                }break;

                case 3:{
                    // Pagar una factura
                    System.out.println("\n--- PAGAR FACTURA ---");
                    System.out.print("Ingrese la cédula del socio: ");
                    String cedula = sc.nextLine();

                    Socio socio = c.buscarSocio(cedula);
                    if(socio == null) {
                        System.out.println("El socio no existe");
                    } else {
                        try {
                            ArrayList<Factura> facturas = c.darFacturasSocio(cedula);

                            if(facturas.isEmpty()) {
                                System.out.println("El socio no tiene facturas pendientes");
                            } else {
                                System.out.println("\nFacturas pendientes:");
                                for(int i = 0; i < facturas.size(); i++) {
                                    System.out.println(i + ". " + facturas.get(i).toString());
                                }

                                System.out.print("\nIngrese el índice de la factura a pagar: ");
                                int indice = Integer.parseInt(sc.nextLine());

                                try {
                                    c.pagarFacturaSocio(cedula, indice);
                                    System.out.println("Factura pagada exitosamente");
                                } catch (IndiceFacturaInvalidoException | FondosInsuficientesException ex) {
                                    System.out.println("Error al pagar factura: " + ex.getMessage());
                                }
                            }
                        } catch (SocioNoExisteException ex) {
                            // por seguridad; esto no debería ocurrir porque ya verificamos con buscarSocio,
                            // pero lo capturamos por si la implementación de Club cambia.
                            System.out.println("Error: " + ex.getMessage());
                        }
                    }

                }break;

                case 4:{
                    // Registrar un consumo en la cuenta de un socio
                    System.out.println("\n--- REGISTRAR CONSUMO ---");
                    System.out.print("Ingrese la cédula del socio: ");
                    String cedula = sc.nextLine();

                    Socio socio = c.buscarSocio(cedula);
                    if(socio == null) {
                        System.out.println("El socio no existe");
                    } else {
                        System.out.println("\nPersonas autorizadas para consumir:");
                        try {
                            ArrayList<String> autorizados = c.darAutorizadosSocio(cedula);
                            for(int i = 0; i < autorizados.size(); i++) {
                                System.out.println(i + ". " + autorizados.get(i));
                            }
                        } catch (SocioNoExisteException ex) {
                            System.out.println("Error: " + ex.getMessage());
                        }

                        System.out.print("\nIngrese el nombre de quien realizó el consumo: ");
                        String nombreCliente = sc.nextLine();

                        System.out.print("Ingrese el concepto del consumo: ");
                        String concepto = sc.nextLine();

                        System.out.print("Ingrese el valor del consumo: ");
                        double valor = Double.parseDouble(sc.nextLine());

                        try {
                            c.registrarConsumo(cedula, nombreCliente, concepto, valor);
                            System.out.println("Consumo registrado exitosamente");
                        } catch (SocioNoExisteException | FondosInsuficientesException ex) {
                            System.out.println("Error al registrar consumo: " + ex.getMessage());
                        }
                    }

                }break;

                case 5:{
                    // Aumentar fondos de la cuenta de un socio
                    System.out.println("\n--- AUMENTAR FONDOS ---");
                    System.out.print("Ingrese la cédula del socio: ");
                    String cedula = sc.nextLine();

                    Socio socio = c.buscarSocio(cedula);
                    if(socio == null) {
                        System.out.println("El socio no existe");
                    } else {
                        System.out.println("Fondos actuales: $" + socio.darFondos());
                        System.out.print("Ingrese el valor a aumentar: ");
                        double valor = Double.parseDouble(sc.nextLine());

                        try {
                            c.aumentarFondosSocio(cedula, valor);
                            System.out.println("Fondos aumentados correctamente");
                        } catch (SocioNoExisteException | MaxFondosExceededException ex) {
                            System.out.println("Error al aumentar fondos: " + ex.getMessage());
                        }
                    }

                }break;

                case 6:{
                    System.out.println("\n¡Gracias por usar el sistema del Club Social!");
                }break;

                default:
                    System.out.println("Opción inválida");
            }

        }while(op!=6);

        sc.close();
    }
}
