package cuenta;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CuentaAhorroTest {

    @Test
    void alIngresarElSaldoAumenta() {
        CuentaAhorro cuenta = new CuentaAhorro("Lucía", 100);

        cuenta.ingresar(50);

        assertEquals(150, cuenta.getSaldo());
    }

    @Test
    void cuandoRetiroMasDineroDelQueDispongoNoMeDeja() {
        CuentaAhorro cuenta = new CuentaAhorro("Lucia", 100);

        cuenta.retirar(200);

        assertFalse(cuenta.retirar(200));
    }

    @Test
    void ingresarNegativo() {
        CuentaAhorro cuenta = new CuentaAhorro("Lucía", 100);
        assertThrows(IllegalArgumentException.class, () -> cuenta.ingresar(-1));
    }

    @Test
    void alRetirarElSaldoDisminuye(){
        CuentaAhorro cuenta = new CuentaAhorro("Lucía", 100);

        cuenta.retirar(100);

        assertEquals(0, cuenta.getSaldo());
    }

    @Test
    void retirarNegativo() {
        CuentaAhorro cuenta = new CuentaAhorro("Lucía", 100);
        assertThrows(IllegalArgumentException.class, () -> cuenta.retirar(-1));
    }

    @Test
    void titular(){
        CuentaAhorro cuenta = new CuentaAhorro("Lucía", 100);

        assertEquals("Lucía", cuenta.getTitular());
    }

    @Test
    void saldoInicialNegativo() {
        assertThrows(IllegalArgumentException.class, () -> new CuentaAhorro("Lucía", -100));
    }

    @Test
    void testToString() {
        CuentaAhorro cuenta = new CuentaAhorro("Lucía", 500);

        assertEquals("Lucía: 500.0 euros", cuenta.toString());
    }
}