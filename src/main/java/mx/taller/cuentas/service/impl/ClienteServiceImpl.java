package mx.taller.cuentas.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import mx.taller.cuentas.exception.ClienteNoEncontradoException;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.ReglaNegocioException;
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

        if (correo == null || !correo.contains("@")) {
            throw new DatoInvalidoException(
                "El correo debe contener @"
            );
        }

        if (repository.findByCorreo(correo).isPresent()) {
            throw new ReglaNegocioException(
                "El correo ya existe"
            );
        }

        Cliente cliente = new Cliente(nombre, correo);

        return repository.save(cliente);
    }

    @Override
    public Cliente buscarPorId(Long id) {

        return repository.findById(id)
            .orElseThrow(() ->
                new ClienteNoEncontradoException(
                    "Cliente no encontrado: " + id
                )
            );
    }

    @Override
    public List<Cliente> listar() {
        return repository.findAll();
    }

    @Override
    public Cliente actualizar(Long id, String nombre, String correo) {

        Cliente cliente = buscarPorId(id);

        if (correo == null || !correo.contains("@")) {
            throw new DatoInvalidoException(
                "El correo debe contener @"
            );
        }

        if (!correo.equals(cliente.getCorreo())
                && repository.findByCorreo(correo).isPresent()) {

            throw new ReglaNegocioException(
                "El correo ya existe"
            );
        }

        cliente.setNombre(nombre);
        cliente.setCorreo(correo);

        return repository.save(cliente);
    }

    @Override
    public void eliminar(Long id) {

        Cliente cliente = buscarPorId(id);

        repository.delete(cliente);
    }
}