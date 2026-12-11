package mx.taller.cuentas.config;

import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import mx.taller.cuentas.mapper.CuentaConSaldoExceptionMapper;
import mx.taller.cuentas.mapper.DatoInvalidoExceptionMapper;
import mx.taller.cuentas.mapper.RecursoNoEncontradoExceptionMapper;
import mx.taller.cuentas.mapper.ReglaNegocioExceptionMapper;
import mx.taller.cuentas.resource.ClienteResource;
import mx.taller.cuentas.resource.CuentaResource;

@Configuration
public class JerseyConfig {

    @Bean
    public ResourceConfig resourceConfig() {

        ResourceConfig config = new ResourceConfig();

        config.register(CuentaResource.class);
        config.register(RecursoNoEncontradoExceptionMapper.class);
        config.register(DatoInvalidoExceptionMapper.class);
        config.register(CuentaConSaldoExceptionMapper.class);
        config.register(ClienteResource.class);
        config.register(ReglaNegocioExceptionMapper.class);

        return config;
    }
}