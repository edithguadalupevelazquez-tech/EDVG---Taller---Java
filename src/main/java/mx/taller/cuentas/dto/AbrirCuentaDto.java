package mx.taller.cuentas.dto;

import java.math.BigDecimal;

public record AbrirCuentaDto(
    String titular,
    BigDecimal saldoInicial
) {
}