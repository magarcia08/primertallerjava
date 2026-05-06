public class Cuenta {

    private String numero;
    private Cliente titular;
    private Movimiento ultimoMovimiento;
    private double saldo;

    public Cuenta(String numero, Cliente titular) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = 0;
    }

    public void setMovimiento(Movimiento movimiento) {
        this.ultimoMovimiento = movimiento;
        this.saldo = this.saldo + movimiento.getCantidad();
    }

    public String getNumero() {
        return numero;
    }

    public Cliente getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }
}
