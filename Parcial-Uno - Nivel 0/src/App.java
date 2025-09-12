import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ServiceCuenta service = new ServiceCuenta();

        int opcion;
        do {
            System.out.println("----- MENU -----");
            System.out.println("1. Listar todas las cuentas Ahorro");
            System.out.println("2. Listar todas las cuentas Corriente");
            System.out.println("3. Crear cuenta de Ahorro");
            System.out.println("4. Crear cuenta Corriente");
            System.out.println("5. Obtener la información de la cuenta por el número de la cuenta");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.println("Cuentas de Ahorro:");
                    for (Ahorro a : service.listarAhorros()) {
                        System.out.println(a);
                    }
                    break;
                case 2:
                    System.out.println("Cuentas Corriente:");
                    for (Corriente c : service.listarCorrientes()) {
                        System.out.println(c);
                    }
                    break;
                case 3:
                    System.out.print("Número de Cuenta: ");
                    String numA = scanner.nextLine();
                    System.out.print("DNI Cliente: ");
                    long dniA = scanner.nextLong();
                    System.out.print("Saldo Actual: ");
                    double saldoA = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Fecha de Creación: ");
                    String fecha = scanner.nextLine();
                    service.agregarAhorro(new Ahorro(numA, dniA, saldoA, fecha));
                    System.out.println("Cuenta de ahorro creada.");
                    break;
                case 4:
                    System.out.print("Número de Cuenta: ");
                    String numC = scanner.nextLine();
                    System.out.print("DNI Cliente: ");
                    long dniC = scanner.nextLong();
                    System.out.print("Saldo Actual: ");
                    double saldoC = scanner.nextDouble();
                    System.out.print("Impuesto: ");
                    double impuesto = scanner.nextDouble();
                    scanner.nextLine();
                    service.agregarCorriente(new Corriente(numC, dniC, saldoC, impuesto));
                    System.out.println("Cuenta corriente creada.");
                    break;
                case 5:
                    System.out.print("Número de Cuenta: ");
                    String numBuscar = scanner.nextLine();
                    Cuenta cuenta = service.obtenerPorNumeroCuenta(numBuscar);
                    if (cuenta != null) {
                        System.out.println(cuenta.toString());
                    } else {
                        System.out.println("Cuenta no encontrada.");
                    }
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
            System.out.println();
        } while (opcion != 0);

        scanner.close();
    }
}