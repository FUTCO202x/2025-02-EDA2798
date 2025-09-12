import java.util.List;
import java.util.Scanner;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) throws Exception {
        ServiceCuenta serviceCuenta = new ServiceCuenta();
        //solamente debe usar este vector no se puede crear otros
        List<Cuenta> cuentas = serviceCuenta.obtenerCuentas();
        int opcion;
        String entradaTexto;
        int entradaNumero;
        double entradaDouble;
        Scanner entrada = new Scanner(System.in);
        do {
            System.out.println("Bienvenido al banco");
            System.out.println("1. Lista de todas las cuentas ahorro");
            System.out.println("2. Lista de todas las cuentas corriente");
            System.out.println("3. Crear nueva cuenta de ahorro");
            System.out.println("4. Crear nueva cuenta corriente");
            System.out.println("5. Obtener la informacion de una cuenta.");
            System.out.println("6. Salir");
            opcion = entrada.nextInt();
            switch (opcion){
                case 1:
                    System.out.println("Cuentas de ahorros");
                    for (Cuenta c : cuentas){
                        if (c instanceof Ahorro){
                            System.out.println(c);
                        }
                    }
                    break;
                case 2:
                    System.out.println("Cuenta corriente");
                    for (Cuenta c : cuentas){
                        if (c instanceof Corriente){
                            System.out.println(c);
                        }
                    }
                    break;
                case 3:
                    System.out.println("Ingrese el numero de cuenta");
                    entradaTexto = entrada.next();
                    System.out.println("Ingrese el DNI");
                    entradaNumero = entrada.nextInt();
                    System.out.println("Ingresar el saldo actual");
                    entradaDouble = entrada.nextDouble();
                    System.out.println("Fecha de creacion");
                    String fecha = entrada.next();
                    Cuenta ahorroNueva = new Ahorro(entradaTexto, entradaNumero, entradaDouble, fecha);
                    serviceCuenta.crearCuenta(ahorroNueva);
                    System.out.println("Cuenta de ahorro creada");
                    break;
                case 4:
                    System.out.println("Ingrese el numero de cuenta");
                    entradaTexto = entrada.next();
                    System.out.println("Ingrese el DNI");
                    entradaNumero = entrada.nextInt();
                    System.out.println("Ingresar el saldo actual");
                    entradaDouble = entrada.nextDouble();
                    System.out.println("Fecha de creacion");
                    double impuesto = entrada.nextDouble();
                    Cuenta corrienteNueva = new Corriente(entradaTexto, entradaNumero, entradaDouble, impuesto);
                    serviceCuenta.crearCuenta(corrienteNueva);
                    System.out.println("Cuenta corriente creada");
                    break;
                case 5:
                    System.out.println("Ingresa el numero de la cuenta");
                    entradaTexto = entrada.next();
                    for (Cuenta c : cuentas){
                        if (c.getNumeroCuenta().equalsIgnoreCase(entradaTexto)){
                            System.out.println("Numero de la cuenta: " + c.getNumeroCuenta());
                            System.out.println("DNI de la cuenta: " + c.getDniCliente());
                            System.out.println("Saldo actual: " + c.getSaldoActual());
                            if (c instanceof Corriente){
                                System.out.println("Tipo: Corriente");
                                System.out.println("Impuesto:" + ((Corriente)c).toString());
                            } else if (c instanceof Ahorro){
                                System.out.println("Tipo: Ahorro");
                                System.out.println("Fecha de creacion: " + ((Ahorro)c).toString());
                            }
                        }
                    }
                    System.out.println("Numero de cuenta no encontrado, digite un nuevo de cuenta valido");
                    break;
                default:
                    System.out.println("Opcion erronea, elija otra");
            }
        } while (opcion != 6);
    }
}
