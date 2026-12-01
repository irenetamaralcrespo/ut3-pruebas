package cuenta;

/**
 * Una cuenta de ahorro muy sencilla.
 *
 * Es el ejemplo con el que repasamos POO y escribimos las primeras pruebas:
 * tiene estado (el saldo), reglas claras y ningún adorno.
 */
public class CuentaAhorro {

    private final String titular;
    private double saldo;

    public CuentaAhorro(String titular, double saldoInicial) {
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo");
        }
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    /**
     * Ingresa dinero en la cuenta.
     *
     * @param importe cantidad a ingresar, mayor que cero
     */
    public void ingresar(double importe) {
        if (importe <= 0) {
            throw new IllegalArgumentException("El importe debe ser mayor que cero");
        }
        saldo = saldo + importe;
    }

    /**
     * Saca dinero de la cuenta, si hay saldo suficiente.
     *
     * @param importe cantidad a retirar, mayor que cero
     * @return true si se ha podido retirar; false si no había saldo suficiente
     */
    public boolean retirar(double importe) {
        if (importe <= 0) {
            throw new IllegalArgumentException("El importe debe ser mayor que cero");
        }
        if (importe > saldo) {
            return false;
        }
        saldo = saldo - importe;
        return true;
    }

    @Override
    public String toString() {
        return titular + ": " + saldo + " euros";
    }
}
