package mx.taller.cuentas.service;

import java.util.List;

import mx.taller.cuentas.model.Cliente;

public interface ClienteService {

    Cliente crear(String nombre, String correo);

    Cliente buscarPorId(Long id);

    List<Cliente> listar();

    Cliente actualizar(Long id, String nombre, String correo);

    void eliminar(Long id);
}