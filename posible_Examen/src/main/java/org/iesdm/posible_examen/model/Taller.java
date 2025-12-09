package org.iesdm.posible_examen.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Taller {

    private int id;
    private String nombre;
    private String descripcion;
    private LocalDateTime fecha;
    private BigDecimal precio;


}
