 public class CuentaBancaria {
    private double saldo;

    public void depositar(double monto) {
        saldo = saldo + monto;
    }

    public void retirar(double monto) {
        if (monto <= saldo) {
            saldo = saldo - monto;
        }
    }

    public double getSaldo() {
        return saldo;
    }
}

