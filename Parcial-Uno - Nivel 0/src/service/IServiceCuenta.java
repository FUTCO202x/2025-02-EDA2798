package service;

import domain.Cuenta;
import java.util.List;

public interface IServiceCuenta {
    List<Cuenta> obtenerCuentas(); // Implementar
    Cuenta obtenernumeroCuenta(String numeroCuenta); // Implementar
    void crearCuenta(Cuenta cuenta); // Implementar
    void retirarDinero(String numeroCuenta,double retiro); // NO Implementar
    void ingresarDinero(String numeroCuenta,double ingreso); // NO Implementar
}
