package org.iesdm.ejercicio_entradas_evento.service;


import org.iesdm.ejercicio_entradas_evento.model.Evento;
import org.iesdm.ejercicio_entradas_evento.repository.EventoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventoService {
    private EventoRepository eventoRepository;

    public EventoService(EventoRepository eventoRepository){this.eventoRepository = eventoRepository;}

    public List<Evento> getAll(){return  eventoRepository.getAll();}

    public Evento findById(Long id){return eventoRepository.findById(id);}


}
