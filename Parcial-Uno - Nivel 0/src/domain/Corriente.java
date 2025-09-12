package domain;

public class Corriente extends Cuenta{
    private double impuesto;

    public Corriente(String numeroCuenta, long dniCliente, double saldoActual, double impuesto) {
        super(numeroCuenta, dniCliente, saldoActual);
        this.impuesto = impuesto;
    }

    @Override
    public String toString() {
        return "Corriente{" +
                "impuesto=" + impuesto +
                '}';
    }
}
