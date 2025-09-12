import java.util.List;
import java.util.Scanner;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;


public class App {
    public static void main(String[] args) throws Exception {
        Scanner Sc = new Scanner(System.in);
        //colocamos la variable para el switch
        int Opcion;

        ServiceCuenta serviceCuenta=new ServiceCuenta();
        //solamente debe usar este vector no se puede crear otros
        List<Cuenta> cuentas=serviceCuenta.obtenerCuentas();

        System.out.println("---Menu---");
        System.out.println("\n1.Listado de cuentas de ahorros. \n2.Listado de cuentas corrientes. \n3.Crear cuenta de ahorro. \n4.Crear cuenta corriente. \n5.Obtener informacion por numero de cuenta. ");
        System.out.print("coloque su opcion: ");
        Opcion = Sc.nextInt();

        switch (Opcion){
            case 1:
                for (Cuenta cuenta:cuentas){
                if(cuenta instanceof Ahorro){
                Cuenta ahorro = cuenta;
                System.out.println(ahorro.toString());
                }
        }
                break;
            
            case 2:
                for (Cuenta cuenta:cuentas){
                    if(cuenta instanceof Corriente){
                    Cuenta corriente=cuenta;
                    System.out.println(corriente.toString());
            }
                }
                break;

            case 3:
                //Opcion de registrar cuenta ahorro
                break;
            
            case 4:
                //Opcion de registrar cuenta corriente
                break;
            
            case 5:
                //Opcion de acceder a cuenta por numero
            default:
                System.err.println("OPCION INCORRECTA!!");
                break;
    }
    }
}

