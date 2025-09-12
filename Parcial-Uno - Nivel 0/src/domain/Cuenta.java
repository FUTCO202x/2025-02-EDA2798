package domain;

public class Cuenta {
    private String numeroCuenta;
    private long dniCliente;
    private double saldoActual;

    public Cuenta(String numeroCuenta, long dniCliente, double saldoActual) {
        this.numeroCuenta = numeroCuenta;
        this.dniCliente = dniCliente;
        this.saldoActual = saldoActual;
    }  

    public String getNumCuenta(){
        return this.numeroCuenta;
    }
    public long getDniCliente(){
        return this.dniCliente;
    }
    public double getSaldo(){
        return this.saldoActual;
    }
    public void setSaldoRetiro(double retiro){
        this.saldoActual -= retiro;
    }
    public void setSaldoIngresar(double ingreso){
        this.saldoActual += ingreso;
    }

    public String toString(){
        return "\n\nNúmero de cuenta: "+numeroCuenta+"\nIdentificación del cliente: "+dniCliente+"\nSaldo actual: "+saldoActual;
    }
}
