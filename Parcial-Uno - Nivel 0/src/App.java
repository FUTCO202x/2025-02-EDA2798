import java.util.List;
import java.util.Scanner;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) throws Exception {
        ServiceCuenta serviceCuenta=new ServiceCuenta();
        //solamente debe usar este vector no se puede crear otros
        List<Cuenta> cuentas=serviceCuenta.obtenerCuentas();
        
        System.out.println("Bienvenido\n");
        System.out.println("1) Listar cuentas de ahorro");
        System.out.println("2) Listar cuentas corrientes");
        System.out.println("3) Crear cuenta de ahorro");
        System.out.println("4) Creacer cuenta corriente");
        System.out.println("5) Obtener datos de una cuenta con su número de cuenta\n");
        System.out.print(">Escoja un opcion: ");
        Scanner x = new Scanner(System.in);
        String op = x.nextLine();

        switch(op){
            case "1":
                Ahorro ahorroDemo = new Ahorro("", 123, 0.0, "");
                for(int i = 0; i < cuentas.size(); i++){
                    if(cuentas.get(i).getClass() == ahorroDemo.getClass()){
                        System.out.println(cuentas.get(i).toString());
                    }
                }
                break;
            case "2":
                Corriente corrienteDemo = new Corriente("", 123, 0.0, 0.5);
                for(int i = 0; i < cuentas.size(); i++){
                    if(cuentas.get(i).getClass() == corrienteDemo.getClass()){
                        System.out.println(cuentas.get(i).toString());
                    }
                }
                break;
            case "3":
                System.out.println("--Crear cuente de ahorros--\n\n");
                System.out.print("Ingrese su DNI: ");
                long dni = x.nextLong();
                System.out.println("Ingrese la fecha actual");
                String fecha = x.nextLine();
                String numCuenta = "10"+cuentas.size();
                Ahorro cuentaAhorro = new Ahorro(numCuenta, dni, 0.0, fecha);
                cuentas.add(cuentaAhorro);
                break;
            
            case "4":
                System.out.println("--Crear cuente corriente--\n\n");
                System.out.print("Ingrese su DNI: ");
                long Dni = x.nextLong();
                String NumCuenta = "10"+cuentas.size();
                Corriente cuentaCorriente = new Corriente(NumCuenta, Dni, 0.0, 0.5);
                cuentas.add(cuentaCorriente);
                break;

            case "5":
                System.out.println("--Bucar cuente--\n\n");
                System.out.print("Ingrese número de cuenta a buscar: ");
                String nnumeroCuenta = x.nextLine();
                for(int i = 0; i < cuentas.size();i++){
                    if(cuentas.get(i).getNumCuenta().equals(nnumeroCuenta)){
                        System.out.println(cuentas.get(i).toString());
                    }
                }

        }
    }
}
