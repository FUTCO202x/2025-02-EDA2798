import java.util.List;

public interface IServiceCuenta {
    void agregarAhorro(Ahorro ahorro);
    void agregarCorriente(Corriente corriente);
    List<Ahorro> listarAhorros();
    List<Corriente> listarCorrientes();
    Cuenta obtenerPorNumeroCuenta(String numeroCuenta);
}