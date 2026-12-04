package mx.taller.cuentas.model;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CuentaTest {

    @Test
    void crearCuenta() {
        Cuenta cuenta = new Cuenta(
            "1000000000",
            "Rocio Juarez",
            new BigDecimal("1000.00")
        );

        assertAll(
            () -> assertEquals("1000000000", cuenta.getNumero()),
            () -> assertEquals("Rocio Juarez", cuenta.getTitular()),
            () -> assertEquals(new BigDecimal("1000.00"), cuenta.getSaldo()),
            () -> assertNull(cuenta.getId())
        );
    }
}