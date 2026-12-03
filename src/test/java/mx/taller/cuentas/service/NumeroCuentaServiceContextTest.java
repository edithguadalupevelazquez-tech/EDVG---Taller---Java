
package mx.taller.cuentas.service;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import mx.taller.cuentas.api.Application;
import mx.taller.cuentas.impl.numerodecuentaserviceimpl;

@SpringBootTest(classes = Application.class)
class NumeroCuentaServiceContextTest {

    private final numerocuentasservice servicio;

    @Autowired
    public NumeroCuentaServiceContextTest(
            numerocuentasservice servicio) {
        this.servicio = servicio;
    }

    @Test
    void debeExistirBeanDelServicio() {
        assertNotNull(servicio);

        assertInstanceOf(
            numerodecuentaserviceimpl.class,
            servicio
        );
    }

    @Test
    void debeGenerarNumeroDeDiezDigitos() {
        String numero = servicio.siguiente();

        assertTrue(numero.matches("\\d{10}"));
    }
}

