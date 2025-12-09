package org.iesdm.ejercicio_wizard_entradas_evento.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Evento {
    private int id;
    private String nombre;
    private String descripcion;
    private LocalDateTime fecha_hora;
    private String lugar;
    private BigDecimal precio_base;
    private BigDecimal recargo_grada;
    private BigDecimal recargo_vip;
}
