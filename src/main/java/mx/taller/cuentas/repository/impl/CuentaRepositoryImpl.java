package mx.taller.cuentas.repository.impl;

import java.util.List;
import java.util.Optional;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.repository.CuentaRepository;

@Repository
public class CuentaRepositoryImpl implements CuentaRepository {

    private final Map<Long, Cuenta> cuentas =
        new ConcurrentHashMap<>();

    private final AtomicLong secuencia = new AtomicLong(0);

    @Override
    public Cuenta save(Cuenta cuenta) {

        if (cuenta.getId() == null) {
            cuenta.setId(secuencia.incrementAndGet());
        }

        cuentas.put(cuenta.getId(), cuenta);

        return cuenta;
    }

    @Override
    public Optional<Cuenta> findById(Long id) {
        return Optional.ofNullable(cuentas.get(id));
    }

    @Override
    public List<Cuenta> findAll() {
        return List.copyOf(cuentas.values());
    }

    @Override
    public void deleteById(Long id) {
        cuentas.remove(id);
    }
}