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
        List<Cuenta> cuentas = serviceCuenta.obtenerCuentas(); // vector principal

        boolean bucle = true;
        while (bucle) {
            System.out.println("Bienvenido al menú ");
            System.out.println("Eliga la opción que necesite ");
            System.out.println("----------------------------------------");
            System.out.println("1. Listar todas las cuentas de Ahorro");
            System.out.println("2. Listar todas las cuentas Corrientes");
            System.out.println("3. Crear Cuenta Corriente");
            System.out.println("4. Crear Cuenta Ahorros");
            System.out.println("5. Obtener información de la cuenta por el número de la cuenta");
            System.out.println("6. Retirar dinero");
            System.out.println("7. Ingresar dinero");
            System.out.println("0. Salir");
            System.out.println("----------------------------------------");
            System.out.print("Digite la opción que necesita:  ");
            int opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1: // listar cuentas de ahorro
                    for (Cuenta c : cuentas) {
                        if (c instanceof Ahorro) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 2: // listar cuentas corrientes
                    for (Cuenta c : cuentas) {
                        if (c instanceof Corriente) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 3: // crear cuenta corriente
                    System.out.print("Ingrese número de cuenta: ");
                    String numCorr = sc.nextLine();
                    System.out.print("Ingrese DNI del cliente: ");
                    long dniCorr = sc.nextLong();
                    System.out.print("Ingrese saldo inicial: ");
                    double saldoCorr = sc.nextDouble();
                    System.out.print("Ingrese interés: ");
                    double interes = sc.nextDouble();

                    Corriente nuevaCorriente = new Corriente(numCorr, dniCorr, saldoCorr, interes);
                    serviceCuenta.crearCuenta(nuevaCorriente);
                    System.out.println(" Cuenta Corriente creada con éxito.");
                    break;

                case 4: // crear cuenta ahorro
                    System.out.print("Ingrese número de cuenta: ");
                    String numAhorro = sc.nextLine();
                    System.out.print("Ingrese DNI del cliente: ");
                    long dniAhorro = sc.nextLong();
                    System.out.print("Ingrese saldo inicial: ");
                    double saldoAhorro = sc.nextDouble();
                    sc.nextLine(); // limpiar buffer
                    System.out.print("Ingrese fecha de vencimiento (YYYY-MM-DD): ");
                    String fecha = sc.nextLine();

                    Ahorro nuevaAhorro = new Ahorro(numAhorro, dniAhorro, saldoAhorro, fecha);
                    serviceCuenta.crearCuenta(nuevaAhorro);
                    System.out.println("Cuenta de Ahorro creada con éxito.");
                    break;

                case 5: // buscar por número de cuenta
                    System.out.print("Ingrese el número de cuenta a buscar: ");
                    String buscarNum = sc.nextLine();
                    Cuenta encontrada = serviceCuenta.obtenernumeroCuenta(buscarNum);
                    if (encontrada != null) {
                        System.out.println("Información de la cuenta: " + encontrada);
                    }
                    break;

                case 6: // retirar dinero
                    System.out.print("Ingrese número de cuenta: ");
                    String numRetiro = sc.nextLine();
                    System.out.print("Ingrese monto a retirar: ");
                    double montoRetiro = sc.nextDouble();
                    serviceCuenta.retirarDinero(numRetiro, montoRetiro);
                    break;

                case 7: // ingresar dinero
                    System.out.print("Ingrese número de cuenta: ");
                    String numIngreso = sc.nextLine();
                    System.out.print("Ingrese monto a ingresar: ");
                    double montoIngreso = sc.nextDouble();
                    serviceCuenta.ingresarDinero(numIngreso, montoIngreso);
                    break;

                case 0: // salir
                    System.out.println(" Saliendo del sistema...");
                    bucle = false;
                    break;

                default:
                    System.out.println(" Opción inválida.");
                    break;
            }
        }

        sc.close();
    }
}
