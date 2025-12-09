package org.iesdm.ejercicio_entradas_evento.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder


public class ComprarEntrada {

    private Integer id;
    private Integer evento_id;
    private String nombre_comprador;
    private String email_comprador;
    private String zona;
    private int numero_entradas;
    private BigDecimal precio_unitario;
    private BigDecimal precio_total;
    private Date fecha_compra;


}
