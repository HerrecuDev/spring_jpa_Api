package org.iesdm.simulacro_examen_banco.repository;

import org.iesdm.simulacro_examen_banco.model.CuentaOrigen;
import org.iesdm.simulacro_examen_banco.model.TransferenciaProgramada;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CuentaRepository {

    private final JdbcTemplate jdbcTemplate;


    public CuentaRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    //Datos de la cuenta
    public List<CuentaOrigen> findAllCuentas(){

        return jdbcTemplate.query("""
                
                SELECT * FROM cuenta_origen
                
                """ ,(rs, rowNum) -> CuentaOrigen.builder()

                        .id(rs.getLong("id"))
                        .alias_cuenta(rs.getString("alias_cuenta"))
                        .iban(rs.getString("iban"))

                        .build());

    }


    public CuentaOrigen findById(Long id){

        return jdbcTemplate.queryForObject("""
                
                SELECT * FROM cuenta_origen
                WHERE id = ?
                
                """, (rs, rowNum) -> CuentaOrigen.builder()

                        .id(rs.getLong("id"))
                        .alias_cuenta(rs.getString("alias_cuenta"))
                        .iban(rs.getString("iban"))


                        .build() );


    }


    //Datos de las trasnferencias

    // - Listado de las transferencias:

    public List<TransferenciaProgramada> findAllTransferencias(){

        return jdbcTemplate.query("""
                
                SELECT * FROM transferencia_programada
                
                """ , (rs, rowNum) -> TransferenciaProgramada.builder()

                            .id(rs.getLong("id"))
                            .cuenta_origen(rs.getLong("cuenta_origen_id"))
                            .nombre_beneficiario(rs.getString("nombre_beneficiario"))
                            .iban_destino(rs.getString("iban_destino"))
                            .importe(rs.getBigDecimal("importe"))
                            .concepto(rs.getString("concepto"))
                            .fecha_programada(rs.getTimestamp("fecha_programada").toLocalDateTime())
                            .fecha_creacion(rs.getTimestamp("fecha_creacion").toLocalDateTime())
                            .estado(rs.getString("estado"))



                            .build());

    }

    //Buscar cuenta por id:

    public TransferenciaProgramada findByIdTrans(Long id){

        return jdbcTemplate.queryForObject("""
                SELECT * FROM transferencia_programada
                WHERE id = ?
                
                """ ,(rs, rowNum) -> TransferenciaProgramada.builder()


                .id(rs.getLong("id"))
                .cuenta_origen(rs.getLong("cuenta_origen_id"))
                .nombre_beneficiario(rs.getString("nombre_beneficiario"))
                .iban_destino(rs.getString("iban_destino"))
                .importe(rs.getBigDecimal("importe"))
                .concepto(rs.getString("concepto"))
                .fecha_programada(rs.getTimestamp("fecha_programada").toLocalDateTime())
                .fecha_creacion(rs.getTimestamp("fecha_creacion").toLocalDateTime())
                .estado(rs.getString("estado"))


                .build());
    }
}
