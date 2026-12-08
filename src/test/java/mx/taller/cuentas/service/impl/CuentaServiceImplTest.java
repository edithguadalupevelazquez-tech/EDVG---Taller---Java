package mx.taller.cuentas.service.impl;
import mx.taller.cuentas.exception.CuentaConSaldoException;
import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import mx.taller.cuentas.exception.CuentaNoEncontradaException;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.repository.CuentaRepository;
import mx.taller.cuentas.service.numerocuentasservice;

@ExtendWith(MockitoExtension.class)
class CuentaServiceImplTest {

    @Mock
    private CuentaRepository cuentaRepository;

    @Mock
    private numerocuentasservice numeroCuentaService;

    @InjectMocks
    private CuentaServiceImpl cuentaService;

    @Test
    @DisplayName("P1: abrir y guardar una cuenta")
    void abrirCuenta() {

        when(numeroCuentaService.siguiente())
            .thenReturn("1000000000");

        when(cuentaRepository.save(any(Cuenta.class)))
            .thenAnswer(invocation -> {
                Cuenta cuenta = invocation.getArgument(0);
                cuenta.setId(1L);
                return cuenta;
            });

        Cuenta cuenta = cuentaService.abrir(
            "Ana López",
            new BigDecimal("100.00")
        );

        assertAll(
            () -> assertEquals(1L, cuenta.getId()),
            () -> assertEquals("1000000000", cuenta.getNumero()),
            () -> assertEquals("Ana López", cuenta.getTitular())
        );

        verify(numeroCuentaService).siguiente();
        verify(cuentaRepository).save(any(Cuenta.class));
    }
    @Test
@DisplayName("P2: consultar una cuenta existente")
void consultarCuentaExistente() {

    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Ana López",
        new BigDecimal("100.00")
    );

    cuenta.setId(1L);

    when(cuentaRepository.findById(1L))
        .thenReturn(Optional.of(cuenta));

    Cuenta resultado = cuentaService.consultar(1L);

    assertSame(cuenta, resultado);

    verify(cuentaRepository).findById(1L);
}
@Test
@DisplayName("P3: consultar una cuenta inexistente")
void consultarCuentaInexistente() {

    when(cuentaRepository.findById(99L))
        .thenReturn(Optional.empty());

    assertThrows(
        CuentaNoEncontradaException.class,
        () -> cuentaService.consultar(99L)
    );

    verify(cuentaRepository).findById(99L);
}
@Test
@DisplayName("P4: listar cuentas")
void listarCuentas() {

    Cuenta cuenta1 = new Cuenta(
        "1000000000",
        "Ana López",
        new BigDecimal("100.00")
    );

    Cuenta cuenta2 = new Cuenta(
        "1000000001",
        "Rocio Juarez",
        new BigDecimal("200.00")
    );

    when(cuentaRepository.findAll())
        .thenReturn(List.of(cuenta1, cuenta2));

    List<Cuenta> resultado = cuentaService.listar();

    assertEquals(2, resultado.size());

    verify(cuentaRepository).findAll();
}
@Test
@DisplayName("P5 R5: actualizar una cuenta inexistente")
void actualizarTitularCuentaInexistente() {

    when(cuentaRepository.findById(99L))
        .thenReturn(Optional.empty());

    assertThrows(
        CuentaNoEncontradaException.class,
        () -> cuentaService.actualizarTitular(
            99L,
            "Ana María López"
        )
    );

    verify(cuentaRepository, never())
        .save(any(Cuenta.class));
}
@Test
@DisplayName("P6: actualizar titular y guardar cuenta")
void actualizarTitularCuentaExistente() {

    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Ana López",
        new BigDecimal("100.00")
    );

    cuenta.setId(1L);

    when(cuentaRepository.findById(1L))
        .thenReturn(Optional.of(cuenta));

    when(cuentaRepository.save(cuenta))
        .thenReturn(cuenta);

    Cuenta resultado = cuentaService.actualizarTitular(
        1L,
        "Ana María López"
    );

    assertEquals("Ana María López", resultado.getTitular());

    verify(cuentaRepository).save(cuenta);
}
@Test
@DisplayName("P7 R5: cerrar una cuenta inexistente")
void cerrarCuentaInexistente() {

    when(cuentaRepository.findById(99L))
        .thenReturn(Optional.empty());

    assertThrows(
        CuentaNoEncontradaException.class,
        () -> cuentaService.cerrar(99L)
    );

    verify(cuentaRepository, never())
        .deleteById(anyLong());
}
@Test
@DisplayName("P8: cerrar una cuenta sin saldo")
void cerrarCuentaSinSaldo() {

    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Ana López",
        new BigDecimal("0.00")
    );

    cuenta.setId(1L);

    when(cuentaRepository.findById(1L))
        .thenReturn(Optional.of(cuenta));

    cuentaService.cerrar(1L);

    verify(cuentaRepository).deleteById(1L);
}
@Test
@DisplayName("P9 R6: cerrar una cuenta con saldo")
void cerrarCuentaConSaldo() {

    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Ana López",
        new BigDecimal("100.00")
    );

    cuenta.setId(1L);

    when(cuentaRepository.findById(1L))
        .thenReturn(Optional.of(cuenta));

    assertThrows(
        CuentaConSaldoException.class,
        () -> cuentaService.cerrar(1L)
    );

    verify(cuentaRepository, never())
        .deleteById(anyLong());
}
@Test
@DisplayName("P10: falla del repositorio al cerrar cuenta")
void cerrarCuentaFallaRepositorio() {

    Cuenta cuenta = new Cuenta(
        "1000000000",
        "Ana López",
        new BigDecimal("0.00")
    );

    cuenta.setId(1L);

    when(cuentaRepository.findById(1L))
        .thenReturn(Optional.of(cuenta));

    doThrow(new IllegalStateException("Error del repositorio"))
        .when(cuentaRepository).deleteById(1L);

    assertThrows(
        IllegalStateException.class,
        () -> cuentaService.cerrar(1L)
    );

    verify(cuentaRepository).deleteById(1L);
}
}
