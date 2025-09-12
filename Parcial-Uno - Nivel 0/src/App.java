import java.util.List;
import java.util.Scanner;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) throws Exception {
        ServiceCuenta serviceCuenta = new ServiceCuenta();
        // solamente debe usar este vector no se puede crear otros
        List<Cuenta> cuentas = serviceCuenta.obtenerCuentas();

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Listar todas las cuentas Ahorro");
            System.out.println("2. Listar todas las cuentas Corriente");
            System.out.println("3. Crear cuenta de Ahorro");
            System.out.println("4. Crear cuenta Corriente");
            System.out.println("5. Obtener la información de la cuenta por número");
            System.out.println("0. Saliendo del sistema");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); //impiar buffer

            switch (opcion) {
                case 1:
                    System.out.println("\n--- LISTA DE CUENTAS AHORRO ---");
                    for (Cuenta c : cuentas) {
                        if (c instanceof Ahorro) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n--- LISTA DE CUENTAS CORRIENTE ---");
                    for (Cuenta c : cuentas) {
                        if (c instanceof Corriente) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Ingrese número de cuenta: ");
                    String numCuentaA = sc.nextLine();
                    System.out.print("Ingrese DNI del cliente: ");
                    long dniA = sc.nextLong();
                    System.out.print("Ingrese saldo inicial: ");
                    double saldoA = sc.nextDouble();
                    sc.nextLine(); // limpiar buffer
                    System.out.print("Ingrese fecha de creación: ");
                    String fecha = sc.nextLine();

                    Ahorro ahorro = new Ahorro(numCuentaA, dniA, saldoA, fecha);
                    serviceCuenta.crearCuenta(ahorro);
                    System.out.println(" Cuenta de Ahorro creada correctamente.");
                    break;

                case 4:
                    System.out.print("Ingrese número de cuenta: ");
                    String numCuentaC = sc.nextLine();
                    System.out.print("Ingrese DNI del cliente: ");
                    long dniC = sc.nextLong();
                    System.out.print("Ingrese saldo inicial: ");
                    double saldoC = sc.nextDouble();
                    System.out.print("Ingrese impuesto: ");
                    double imp = sc.nextDouble();

                    Corriente corriente = new Corriente(numCuentaC, dniC, saldoC, imp);
                    serviceCuenta.crearCuenta(corriente);
                    System.out.println(" Cuenta Corriente creada correctamente.");
                    break;

                case 5:
                    System.out.print("Ingrese número de cuenta a buscar: ");
                    String buscarNum = sc.nextLine();
                    Cuenta encontrada = serviceCuenta.obtenernumeroCuenta(buscarNum);

                    if (encontrada != null) {
                        System.out.println("\n--- INFORMACIÓN DE LA CUENTA ---");
                        System.out.println(encontrada);
                    } else {
                        System.out.println(" No se encontró ninguna cuenta con ese número.");
                    }
                    break;

                case 0:
                    System.out.println(" Saliendo del sistema...");
                    break;

                default:
                    System.out.println(" Opción no válida, intente de nuevo.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
