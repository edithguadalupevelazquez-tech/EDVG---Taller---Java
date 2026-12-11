package mx.taller.cuentas.service.impl;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas.exception.ClienteNoEncontradoException;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.ReglaNegocioException;
import mx.taller.cuentas.model.Cliente;
import mx.taller.cuentas.repository.ClienteRepository;

@ExtendWith(MockitoExtension.class)
class ClienteServiceImplTest {

    @Mock
    private ClienteRepository repository;

    @InjectMocks
    private ClienteServiceImpl servicio;

    @Test
    void debeCrearClienteCorrectamente() {

        when(repository.findByCorreo("ana@example.com"))
            .thenReturn(Optional.empty());

        when(repository.save(any(Cliente.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        Cliente resultado = servicio.crear(
            "Ana López", "ana@example.com"
        );

        assertNotNull(resultado);
        assertEquals("Ana López", resultado.getNombre());
        assertEquals("ana@example.com", resultado.getCorreo());
        assertTrue(resultado.isActivo());

        verify(repository).save(any(Cliente.class));
    }

    @Test
    void debeRechazarCorreoInvalido() {

        assertThrows(
            DatoInvalidoException.class,
            () -> servicio.crear("Ana López", "correo-invalido")
        );

        verify(repository, never()).save(any(Cliente.class));
    }

    @Test
    void debeBuscarClientePorId() {

        Cliente cliente = new Cliente(
            "Ana López", "ana@example.com"
        );

        when(repository.findById(1L))
            .thenReturn(Optional.of(cliente));

        Cliente resultado = servicio.buscarPorId(1L);

        assertNotNull(resultado);
        assertEquals("Ana López", resultado.getNombre());

        verify(repository).findById(1L);
    }

    @Test
    void debeRechazarClienteNoEncontrado() {

        when(repository.findById(99L))
            .thenReturn(Optional.empty());

        assertThrows(
            ClienteNoEncontradoException.class,
            () -> servicio.buscarPorId(99L)
        );
    }
    @Test
void debeListarClientes() {

    Cliente cliente = new Cliente(
        "Ana López", "ana@example.com"
    );

    when(repository.findAll())
        .thenReturn(java.util.List.of(cliente));

    var resultado = servicio.listar();

    assertNotNull(resultado);
    assertEquals(1, resultado.size());
    assertEquals("Ana López", resultado.get(0).getNombre());
}

@Test
void debeActualizarCliente() {

    Cliente cliente = new Cliente(
        "Ana López", "ana@example.com"
    );

    when(repository.findById(1L))
        .thenReturn(Optional.of(cliente));

    when(repository.save(any(Cliente.class)))
        .thenAnswer(invocation -> invocation.getArgument(0));

    Cliente resultado = servicio.actualizar(
        1L, "Ana Díaz", "ana@example.com"
    );

    assertNotNull(resultado);
    assertEquals("Ana Díaz", resultado.getNombre());
    verify(repository).save(cliente);
}

@Test
void debeEliminarCliente() {

    Cliente cliente = new Cliente(
        "Ana López", "ana@example.com"
    );

    when(repository.findById(1L))
        .thenReturn(Optional.of(cliente));

    servicio.eliminar(1L);

    verify(repository).delete(cliente);
}
@Test
void debeRechazarCorreoDuplicado() {

    Cliente existente = new Cliente(
        "Ana López", "ana@example.com"
    );

    when(repository.findByCorreo("ana@example.com"))
        .thenReturn(Optional.of(existente));

    assertThrows(
        ReglaNegocioException.class,
        () -> servicio.crear("María Pérez", "ana@example.com")
    );

    verify(repository, never()).save(any(Cliente.class));
}
}