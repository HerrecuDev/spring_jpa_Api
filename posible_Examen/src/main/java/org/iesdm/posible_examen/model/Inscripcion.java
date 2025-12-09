package org.iesdm.posible_examen.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Inscripcion {

    private Integer id;
    private Integer taller_id;
    private String nombre_participantes;
    private String email_participantes;
    private int numero_asistentes;
    private BigDecimal precio_total;
}
