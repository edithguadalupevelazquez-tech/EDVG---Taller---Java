package mx.taller.cuentas.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import mx.taller.cuentas.service.numerocuentasservice;
@Slf4j
@Component
public class inicioRunner implements CommandLineRunner {

    private final numerocuentasservice numerocuentasservice;

    public inicioRunner(numerocuentasservice numerocuentasservice) {
        this.numerocuentasservice = numerocuentasservice;
    }

    @Override
    public void run(String... args) throws Exception {
       log.debug("iniciando la aplicacion");
       log.debug("siguiente numero de cuenta: {}", numerocuentasservice.siguiente());
    }
 
    

}
