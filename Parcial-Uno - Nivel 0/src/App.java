import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        ServiceCuenta service = new ServiceCuenta();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("1. Listar cuentas Ahorro");
            System.out.println("2. Listar cuentas Corriente");
            System.out.println("3. Crear cuenta Ahorro");
            System.out.println("4. Crear cuenta Corriente");
            System.out.println("5. Buscar cuenta por número");
            System.out.println("0. Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    for (Cuenta c : service.obtenerCuentas()) {
                        if (c instanceof Ahorro) System.out.println(c);
                    }
                    break;
                case 2:
                    for (Cuenta c : service.obtenerCuentas()) {
                        if (c instanceof Corriente) System.out.println(c);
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
                    System.out.print("Fecha creación: ");
                    String fecha = sc.nextLine();
                    service.agregarCuenta(new Ahorro(numA, dniA, saldoA, fecha));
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
                    service.agregarCuenta(new Corriente(numC, dniC, saldoC, imp));
                    break;
                case 5:
                    System.out.print("Número de cuenta: ");
                    String numBuscar = sc.nextLine();
                    Cuenta cuenta = service.buscarPorNumero(numBuscar);
                    System.out.println(cuenta != null ? cuenta : "No encontrada");
                    break;
            }
        } while (opcion != 0);
        sc.close();
    }
}