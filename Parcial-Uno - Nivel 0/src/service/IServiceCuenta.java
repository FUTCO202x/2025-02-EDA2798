package service;

import domain.Cuenta;
import java.util.List;

public interface IServiceCuenta {
    List<Cuenta> obtenerCuentas();
    void agregarCuenta(Cuenta cuenta);
    Cuenta buscarPorNumero(String numeroCuenta);
}
    
