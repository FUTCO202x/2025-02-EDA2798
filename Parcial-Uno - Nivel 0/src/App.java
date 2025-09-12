import java.util.List;
import java.util.Scanner;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) throws Exception {
        ServiceCuenta serviceCuenta = new ServiceCuenta();
        List<Cuenta> cuentas = serviceCuenta.obtenerCuentas();

        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n MENÚ CUENTAS ");
            System.out.println("1. Listar todas las cuentas Ahorro");
            System.out.println("2. Listar todas las cuentas Corriente");
            System.out.println("3. Crear cuenta de Ahorro");
            System.out.println("4. Crear cuenta Corriente");
            System.out.println("5. Obtener información de una cuenta");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("\nCuentas Ahorro");
                    for (Cuenta c : cuentas) {
                        if (c instanceof Ahorro) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 2:
                    System.out.println("\nCuentas Corriente ");
                    for (Cuenta c : cuentas) {
                        if (c instanceof Corriente) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 3:
                    System.out.println("\nCrear cuenta de Ahorro ");
                    System.out.print("Ingrese número de cuenta: ");
                    String numAhorro = scanner.next();
                    System.out.print("Ingrese id del cliente: ");
                    int idClienteA = scanner.nextInt();
                    System.out.print("Ingrese saldo inicial: ");
                    double saldoA = scanner.nextDouble();
                    System.out.print("Ingrese fecha de apertura (YYYY-MM-DD): ");
                    String fecha = scanner.next();

                    serviceCuenta.crearCuenta(new Ahorro(numAhorro, idClienteA, saldoA, fecha));
                    System.out.println("Cuenta de Ahorro creada.");
                    break;

                case 4:
                    System.out.println("\nCrear cuenta Corriente");
                    System.out.print("Ingrese número de cuenta: ");
                    String numCorriente = scanner.next();
                    System.out.print("Ingrese id del cliente: ");
                    int idClienteC = scanner.nextInt();
                    System.out.print("Ingrese saldo inicial: ");
                    double saldoC = scanner.nextDouble();
                    System.out.print("Ingrese interés: ");
                    double interes = scanner.nextDouble();

                    serviceCuenta.crearCuenta(new Corriente(numCorriente, idClienteC, saldoC, interes));
                    System.out.println("Cuenta Corriente creada.");
                    break;

                case 5:
                    System.out.println("\n Buscar cuenta ");
                    System.out.print("Ingrese número de cuenta: ");
                    String buscarNum = scanner.next();
                    Cuenta encontrada = serviceCuenta.obtenernumeroCuenta(buscarNum);
                    if (encontrada != null) {
                        System.out.println("Información de la cuenta:");
                        System.out.println(encontrada);
                    } else {
                        System.out.println("Cuenta no encontrada.");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        scanner.close();
    }
}

