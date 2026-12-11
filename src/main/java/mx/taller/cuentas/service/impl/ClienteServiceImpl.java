package mx.taller.cuentas.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import mx.taller.cuentas.model.Cliente;
import mx.taller.cuentas.repository.ClienteRepository;
import mx.taller.cuentas.service.ClienteService;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository repository;

    public ClienteServiceImpl(ClienteRepository repository) {
        this.repository = repository;
    }

    @Override
    public Cliente crear(String nombre, String correo) {
        return null;
    }

    @Override
    public Cliente buscarPorId(Long id) {
        return null;
    }

    @Override
    public List<Cliente> listar() {
        return null;
    }

    @Override
    public Cliente actualizar(Long id, String nombre, String correo) {
        return null;
    }

    @Override
    public void eliminar(Long id) {
    }
}