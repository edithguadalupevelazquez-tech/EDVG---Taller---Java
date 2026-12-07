package mx.taller.cuentas.util;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

import mx.taller.cuentas.exception.MontoInvalidoException;
import mx.taller.cuentas.exception.DatoInvalidoException;

public class MontoUtilTest {

    @Test
    @DisplayName("Un monto positivo es valido")
    void montoPositivo() {
        assertDoesNotThrow(
            () -> MontoUtil.validarPositivo(new BigDecimal("50.00"))
        );
    }

    @Test
    @DisplayName("Cero, negativo y nulo son invalidos")
    void montosInvalidos() {
        assertAll(
            () -> assertThrows(
                MontoInvalidoException.class,
                () -> MontoUtil.validarPositivo(BigDecimal.ZERO)
            ),
            () -> assertThrows(
                MontoInvalidoException.class,
                () -> MontoUtil.validarPositivo(new BigDecimal("-1.00"))
            ),
            () -> assertThrows(
                MontoInvalidoException.class,
                () -> MontoUtil.validarPositivo(null)
            )
        );
    }

    @Test
    @DisplayName("MontoInvalidoException es DatoInvalidoException")
    void verificarHerencia() {
        assertInstanceOf(
            DatoInvalidoException.class,
            new MontoInvalidoException("Monto invalido")
        );
    }
}