package service;

import java.util.List;

import domain.Cuenta;

public interface IServiceCuenta {
    List<Cuenta> obtenerCuentas(); // Implementar - checked
    Cuenta obtenernumeroCuenta(String numeroCuenta); // Implementar - check
    void crearCuenta(Cuenta cuenta); // Implementar . checked
    void retirarDinero(String numeroCuenta,double retiro); // NO Implementar
    void ingresarDinero(String numeroCuenta,double ingreso); // NO Implementar
}
