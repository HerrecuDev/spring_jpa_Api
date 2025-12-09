package org.iesdm.posible_examen.repository;

import org.iesdm.posible_examen.model.Inscripcion;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public class InscripcionRepository {

    private final JdbcTemplate jdbc;


    public InscripcionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }


    //Para guardar una nueva incripcion

    public void save(Inscripcion inscripcion){

        String sql = " INSERT INTO inscripcion(taller_id , nombre_participantes, email_participantes , numero_asistentes ,  precio-total" +

                                                " VALUES (?,                    ?,                  ?,                  ?,              ?)";

        jdbc.update(sql,

                inscripcion.getTaller_id(),
                inscripcion.getNombre_participantes(),
                inscripcion.getEmail_participantes(),
                inscripcion.getNumero_asistentes(),
                inscripcion.getPrecio_total()

                );

    }

    //Listar todas las incripciones

    public List<Inscripcion> findAll() {

        String sql = "Select * FROM inscripcion";

        return jdbc.query(sql,







                )
    }





}
