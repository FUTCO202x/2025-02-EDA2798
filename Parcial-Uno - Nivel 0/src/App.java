import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import java.util.List;
import java.util.Scanner;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        ServiceCuenta serviceCuenta=new ServiceCuenta();
        //solamente debe usar este vector no se puede crear otros
        List<Cuenta> cuentas = serviceCuenta.obtenerCuentas();

        while (true) {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("a. Listar todas las cuentas Ahorro");
            System.out.println("b. Listar todas las cuentas Corriente");
            System.out.println("c. Crear cuenta de Ahorro");
            System.out.println("d. Crear cuenta Corriente");
            System.out.println("e. Obtener la información de la cuenta por número");
            System.out.println("f. Salir");
            System.out.print("Seleccione una opción: ");
            String opcion = sc.nextLine();

            switch (opcion.toLowerCase()) {
                case "a":
                    System.out.println("---- Cuentas de Ahorro ----");
                    for (Cuenta c : cuentas) {
                        if (c instanceof Ahorro) {
                            System.out.println(c);
                        }
                    }
                    break;

                case "b":
                    System.out.println("---- Cuentas Corriente ----");
                    for (Cuenta c : cuentas) {
                        if (c instanceof Corriente) {
                            System.out.println(c);
                        }
                    }
                    break;

                case "c":
                    System.out.print("Ingrese número de cuenta: ");
                    String numA = sc.nextLine();
                    System.out.print("Ingrese DNI cliente: ");
                    long dniA = Long.parseLong(sc.nextLine());
                    System.out.print("Ingrese saldo inicial: ");
                    double saldoA = Double.parseDouble(sc.nextLine());
                    System.out.print("Ingrese fecha de creación (YYYY-MM-DD): ");
                    String fecha = sc.nextLine();

                    cuentas.add(new Ahorro(numA, dniA, saldoA, fecha));
                    System.out.println("Cuenta de Ahorro creada con éxito.");
                    break;

                case "d":
                    System.out.print("Ingrese número de cuenta: ");
                    String numC = sc.nextLine();
                    System.out.print("Ingrese DNI cliente: ");
                    long dniC = Long.parseLong(sc.nextLine());
                    System.out.print("Ingrese saldo inicial: ");
                    double saldoC = Double.parseDouble(sc.nextLine());
                    System.out.print("Ingrese impuesto: ");
                    double impuesto = Double.parseDouble(sc.nextLine());

                    cuentas.add(new Corriente(numC, dniC, saldoC, impuesto));
                    System.out.println("Cuenta Corriente creada con éxito.");
                    break;

                case "e":
                    System.out.print("Ingrese número de cuenta: ");
                    String buscar = sc.nextLine();
                    Cuenta encontrada = null;
                    for (Cuenta c : cuentas) {
                        if (c.getNumeroCuenta().equals(buscar)) {
                            encontrada = c;
                            break;
                        }
                    }
                    if (encontrada != null) {
                        System.out.println("Cuenta encontrada: " + encontrada);
                    } else {
                        System.out.println("No se encontró la cuenta con número " + buscar);
                    }
                    break;

                case "f":
                    System.out.println("Saliendo del sistema...");
                    sc.close();
                    return;

                default:
                    System.out.println("Opción no válida.");
            }
        }
    
    }
}
