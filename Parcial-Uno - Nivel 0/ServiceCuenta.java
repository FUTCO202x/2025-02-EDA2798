import java.util.ArrayList;
import java.util.List;

public class ServiceCuenta implements IServiceCuenta {
    private List<Ahorro> ahorros = new ArrayList<>();
    private List<Corriente> corrientes = new ArrayList<>();

    @Override
    public void agregarAhorro(Ahorro ahorro) {
        ahorros.add(ahorro);
    }

    @Override
    public void agregarCorriente(Corriente corriente) {
        corrientes.add(corriente);
    }

    @Override
    public List<Ahorro> listarAhorros() {
        return ahorros;
    }

    @Override
    public List<Corriente> listarCorrientes() {
        return corrientes;
    }

    @Override
    public Cuenta obtenerPorNumeroCuenta(String numeroCuenta) {
        for (Ahorro a : ahorros) {
            if (a.getNumeroCuenta().equals(numeroCuenta)) {
                return a;
            }
        }
        for (Corriente c : corrientes) {
            if (c.getNumeroCuenta().equals(numeroCuenta)) {
                return c;
            }
        }
        return null;
    }
}