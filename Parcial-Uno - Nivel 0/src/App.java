import java.util.List;
import java.util.Scanner;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) {
        ServiceCuenta serviceCuenta = new ServiceCuenta();
        List<Cuenta> cuentas = serviceCuenta.obtenerCuentas();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Listar cuentas Ahorro");
            System.out.println("2. Listar cuentas Corriente");
            System.out.println("3. Crear cuenta Ahorro");
            System.out.println("4. Crear cuenta Corriente");
            System.out.println("5. Obtener información por número de cuenta");
            System.out.println("6. Retirar dinero");
            System.out.println("7. Ingresar dinero");
            System.out.println("0. Salir");
            System.out.print("Seleccione opción: ");
            int op = sc.nextInt();
            sc.nextLine();

            if (op == 0) break;

            switch (op) {
                case 1:
                    System.out.println("Cuentas Ahorro:");
                    for (Cuenta cuenta : cuentas) {
                        if (cuenta instanceof Ahorro) {
                            System.out.println(cuenta.toString());
                        }
                    }
                    break;
                case 2:
                    System.out.println("Cuentas Corriente:");
                    for (Cuenta cuenta : cuentas) {
                        if (cuenta instanceof Corriente) {
                            System.out.println(cuenta.toString());
                        }
                    }
                    break;
                case 3:
                    System.out.print("Número de cuenta: ");
                    String numA = sc.nextLine();
                    System.out.print("DNI cliente: ");
                    long dniA = sc.nextLong();
                    System.out.print("Saldo inicial: ");
                    double saldoA = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Fecha de creación (YYYY-MM-DD): ");
                    String fecha = sc.nextLine();
                    serviceCuenta.crearCuenta(new Ahorro(numA, dniA, saldoA, fecha));
                    break;
                case 4:
                    System.out.print("Número de cuenta: ");
                    String numC = sc.nextLine();
                    System.out.print("DNI cliente: ");
                    long dniC = sc.nextLong();
                    System.out.print("Saldo inicial: ");
                    double saldoC = sc.nextDouble();
                    System.out.print("Impuesto: ");
                    double imp = sc.nextDouble();
                    sc.nextLine();
                    serviceCuenta.crearCuenta(new Corriente(numC, dniC, saldoC, imp));
                    break;
                case 5:
                    System.out.print("Ingrese número de cuenta: ");
                    String buscar = sc.nextLine();
                    Cuenta c = serviceCuenta.obtenerNumeroCuenta(buscar);
                    if (c != null) {
                        System.out.println(c.toString());
                    } else {
                        System.out.println("Cuenta no encontrada.");
                    }
                    break;
                case 6:
                    System.out.print("Número de cuenta: ");
                    String numRet = sc.nextLine();
                    System.out.print("Monto a retirar: ");
                    double montoRet = sc.nextDouble();
                    sc.nextLine();
                    serviceCuenta.retirarDinero(numRet, montoRet);
                    break;
                case 7:
                    System.out.print("Número de cuenta: ");
                    String numIng = sc.nextLine();
                    System.out.print("Monto a ingresar: ");
                    double montoIng = sc.nextDouble();
                    sc.nextLine();
                    serviceCuenta.ingresarDinero(numIng, montoIng);
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
        sc.close();
    }
}