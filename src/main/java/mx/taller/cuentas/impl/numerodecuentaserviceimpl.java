package mx.taller.cuentas.impl;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import mx.taller.cuentas.service.numerocuentasservice;

@Service
public class numerodecuentaserviceimpl implements numerocuentasservice {

    private final AtomicLong contador = new AtomicLong(1_000_000_000L);

    @Override
    public String siguiente() {
        return Long.toString(contador.getAndIncrement());
    }
}