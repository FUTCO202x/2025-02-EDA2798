import java.util.List;
import java.util.Scanner;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        ServiceCuenta serviceCuenta = new ServiceCuenta();

        int opcion;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Listar cuentas de Ahorro");
            System.out.println("2. Listar cuentas Corriente");
            System.out.println("3. Crear cuenta de Ahorro");
            System.out.println("4. Crear cuenta Corriente");
            System.out.println("5. Buscar cuenta por número");
            System.out.println("0. Salir");
            System.out.print("Seleccione opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("\n--- Cuentas de Ahorro ---");
                    for (Cuenta c : serviceCuenta.obtenerCuentas()) {
                        if (c instanceof Ahorro) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n--- Cuentas Corriente ---");
                    for (Cuenta c : serviceCuenta.obtenerCuentas()) {
                        if (c instanceof Corriente) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 3:
                    System.out.println("\n--- Crear Cuenta Ahorro ---");
                    System.out.print("Número cuenta: ");
                    String numA = sc.nextLine();
                    System.out.print("DNI cliente: ");
                    long dniA = sc.nextLong();
                    System.out.print("Saldo inicial: ");
                    double saldoA = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Fecha creación (YYYY-MM-DD): ");
                    String fecha = sc.nextLine();
                    serviceCuenta.crearCuenta(new Ahorro(numA, dniA, saldoA, fecha));
                    System.out.println("Cuenta Ahorro creada con éxito!");
                    break;

                case 4:
                    System.out.println("\n--- Crear Cuenta Corriente ---");
                    System.out.print("Número cuenta: ");
                    String numC = sc.nextLine();
                    System.out.print("DNI cliente: ");
                    long dniC = sc.nextLong();
                    System.out.print("Saldo inicial: ");
                    double saldoC = sc.nextDouble();
                    System.out.print("Impuesto: ");
                    double impuesto = sc.nextDouble();
                    serviceCuenta.crearCuenta(new Corriente(numC, dniC, saldoC, impuesto));
                    System.out.println("Cuenta Corriente creada con éxito!");
                    break;

                case 5:
                    System.out.println("\n--- Buscar Cuenta ---");
                    System.out.print("Ingrese número de cuenta: ");
                    String buscar = sc.nextLine();
                    Cuenta encontrada = serviceCuenta.obtenernumeroCuenta(buscar);
                    if (encontrada != null) {
                        System.out.println("Cuenta encontrada: " + encontrada);
                    } else {
                        System.out.println("No existe una cuenta con ese número.");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida!");
            }

        } while (opcion != 0);

        sc.close();
    }
}

