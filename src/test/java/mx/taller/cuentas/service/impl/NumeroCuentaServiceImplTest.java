
package mx.taller.cuentas.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas.impl.numerodecuentaserviceimpl;

class NumeroCuentaServiceImplTest {

    private numerodecuentaserviceimpl servicio;

    @BeforeEach
    void setUp() {
        servicio = new numerodecuentaserviceimpl();
    }

    @Test
    void debeGenerarNumeroDeDiezDigitos() {
        String numero = servicio.siguiente();

        assertTrue(numero.matches("\\d{10}"));
    }

    @Test
    void debeGenerarNumerosDistintosYConsecutivos() {
        String primero = servicio.siguiente();
        String segundo = servicio.siguiente();

        assertNotEquals(primero, segundo);

        assertEquals(
            Long.parseLong(primero) + 1,
            Long.parseLong(segundo)
        );
    }
}

