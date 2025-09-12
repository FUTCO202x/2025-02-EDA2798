import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import java.util.List;
import java.util.Scanner;
import service.ServiceCuenta;

public class App {
    private static ServiceCuenta service = new ServiceCuenta();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = Integer.parseInt(scanner.nextLine());
            switch (opcion) {
                case 1:
                    listarCuentasAhorro();
                    break;
                case 2:
                    listarCuentasCorriente();
                    break;
                case 3:
                    crearCuentaAhorro();
                    break;
                case 4:
                    crearCuentaCorriente();
                    break;
                case 5:
                    obtenerCuentaPorNumero();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n--- Menú ---");
        System.out.println("1. Listar todas las cuentas Ahorro");
        System.out.println("2. Listar todas las cuentas Corriente");
        System.out.println("3. Crear cuenta de Ahorro");
        System.out.println("4. Crear cuenta Corriente");
        System.out.println("5. Obtener información de la cuenta por número");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void listarCuentasAhorro() {
        List<Ahorro> cuentas = service.listarCuentasAhorro();
        if (cuentas.isEmpty()) {
            System.out.println("No hay cuentas de ahorro registradas.");
        } else {
            cuentas.forEach(System.out::println);
        }
    }

    private static void listarCuentasCorriente() {
        List<Corriente> cuentas = service.listarCuentasCorriente();
        if (cuentas.isEmpty()) {
            System.out.println("No hay cuentas corrientes registradas.");
        } else {
            cuentas.forEach(System.out::println);
        }
    }

    private static void crearCuentaAhorro() {
        System.out.print("Número de cuenta: ");
        String numero = scanner.nextLine();
        System.out.print("DNI cliente: ");
        long dni = Long.parseLong(scanner.nextLine());
        System.out.print("Saldo actual: ");
        double saldo = Double.parseDouble(scanner.nextLine());
        System.out.print("Fecha de creación (yyyy-mm-dd): ");
        String fecha = scanner.nextLine();

        Ahorro cuenta = new Ahorro(numero, dni, saldo, fecha);
        service.agregarCuentaAhorro(cuenta);
        System.out.println("Cuenta de ahorro creada correctamente.");
    }

    private static void crearCuentaCorriente() {
        System.out.print("Número de cuenta: ");
        String numero = scanner.nextLine();
        System.out.print("DNI cliente: ");
        long dni = Long.parseLong(scanner.nextLine());
        System.out.print("Saldo actual: ");
        double saldo = Double.parseDouble(scanner.nextLine());
        System.out.print("Impuesto: ");
        double impuesto = Double.parseDouble(scanner.nextLine());

        Corriente corriente = new Corriente(numero, dni, saldo, impuesto);
        service.agregarCuentaCorriente(corriente);
        System.out.println("Cuenta corriente creada correctamente.");
    }

    private static void obtenerCuentaPorNumero() {
        System.out.print("Ingrese número de cuenta: ");
        String numero = scanner.nextLine();
        Cuenta cuenta = service.obtenernumeroCuenta(numero);
        if (cuenta != null) {
            System.out.println(cuenta.toString());
        } else {
            System.out.println("Cuenta no encontrada.");
        }
    }
}
