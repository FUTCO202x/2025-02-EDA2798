package domain;

public class Ahorro extends Cuenta{
    private String fechaCreacion;


    public Ahorro() {
    }



    public Ahorro(String numeroCuenta, long dniCliente, double saldoActual, String fechaCreacion) {
        super(numeroCuenta, dniCliente, saldoActual);
        this.fechaCreacion = fechaCreacion;
    }



    @Override
    public String toString() {
        return "Ahorro [fechaCreacion=" + fechaCreacion + ", NumeroCuenta=" + getNumeroCuenta()
                + ", DniCliente=" + getDniCliente() + ", SaldoActual=" + getSaldoActual() +"]";
    }

    

    

    
}
