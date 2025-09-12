package service;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import java.util.List;

public interface IServiceCuenta {

    List<Cuenta> obtenerCuentas(); // Implementar

    Cuenta obtenernumeroCuenta(String numeroCuenta); // Implementar

    void crearCuenta(Cuenta cuenta); // Implementar

    void retirarDinero(String numeroCuenta, double retiro); // NO Implementar

    void ingresarDinero(String numeroCuenta, double ingreso); // NO Implementar

    void agregarCuentaAhorro(Ahorro cuenta);

    void agregarCuentaCorriente(Corriente cuenta);

    List<Ahorro> listarCuentasAhorro();

    List<Corriente> listarCuentasCorriente();
}


