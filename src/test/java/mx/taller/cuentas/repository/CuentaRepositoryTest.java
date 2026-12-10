package mx.taller.cuentas.repository;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.test.context.ContextConfiguration;

import mx.taller.cuentas.api.Application;
import mx.taller.cuentas.enums.EstatusCuenta;
import mx.taller.cuentas.model.Cuenta;

@DataJpaTest
@ContextConfiguration(classes = Application.class)
class CuentaRepositoryTest {

    private final CuentaRepository repository;
    private final TestEntityManager entityManager;

    @Autowired
    public CuentaRepositoryTest(
            CuentaRepository repository,
            TestEntityManager entityManager) {

        this.repository = repository;
        this.entityManager = entityManager;
    }

    @Test
    void debeGuardarCuenta() {

        Cuenta cuenta = new Cuenta(
            "1000000001",
            "Ana López",
            new BigDecimal("100.00")
        );

        Cuenta guardada = repository.save(cuenta);

        assertNotNull(guardada.getId());
    }

    @Test
    void debeBuscarCuentaPorId() {

        Cuenta cuenta = new Cuenta(
            "1000000001",
            "Ana López",
            new BigDecimal("100.00")
        );

        Cuenta guardada = repository.save(cuenta);
        Long id = guardada.getId();

        entityManager.flush();
        entityManager.clear();

        Optional<Cuenta> resultado = repository.findById(id);

        assertTrue(resultado.isPresent());

        Cuenta encontrada = resultado.get();

        assertEquals("1000000001", encontrada.getNumero());
        assertEquals("Ana López", encontrada.getTitular());
        assertEquals(new BigDecimal("100.00"), encontrada.getSaldo());
        assertEquals(EstatusCuenta.ACTIVA, encontrada.getEstatus());
    }

    @Test
    void debeBuscarCuentaPorNumero() {

        Cuenta cuenta = new Cuenta(
            "1000000001",
            "Ana López",
            new BigDecimal("100.00")
        );

        repository.save(cuenta);

        entityManager.flush();
        entityManager.clear();

        Optional<Cuenta> encontrada =
            repository.findByNumero("1000000001");

        assertTrue(encontrada.isPresent());
        assertEquals("Ana López", encontrada.get().getTitular());

        assertTrue(
            repository.findByNumero("9999999999").isEmpty()
        );
    }

    @Test
    void debeEliminarCuenta() {

        Cuenta cuenta = new Cuenta(
            "1000000001",
            "Ana López",
            new BigDecimal("100.00")
        );

        Cuenta guardada = repository.save(cuenta);
        Long id = guardada.getId();

        repository.deleteById(id);

        entityManager.flush();
        entityManager.clear();

        assertTrue(repository.findById(id).isEmpty());
    }
}