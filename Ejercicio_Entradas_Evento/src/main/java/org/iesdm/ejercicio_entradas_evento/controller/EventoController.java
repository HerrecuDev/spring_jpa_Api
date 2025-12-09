package org.iesdm.ejercicio_entradas_evento.controller;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.iesdm.ejercicio_entradas_evento.dto.PostPaso2DTO;
import org.iesdm.ejercicio_entradas_evento.model.ComprarEntrada;
import org.iesdm.ejercicio_entradas_evento.model.Evento;
import org.iesdm.ejercicio_entradas_evento.service.EventoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Slf4j
@Controller
@RequestMapping("/eventos")
@SessionAttributes({"evento" , "comprarEntrada"})
public class EventoController {

    private final EventoService eventoService;

    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping("/comprar/paso1")
    public String paso1Get(Evento evento , ComprarEntrada comprarEntrada ,
                           Model model){

        log.info("paso1Get {}" , evento);

        var eventos = eventoService.getAll();

        model.addAttribute("eventos" , eventos);
        model.addAttribute("eventoGet" , evento);
        model.addAttribute("numeroEntradas" , comprarEntrada != null ? comprarEntrada.getNumero_entradas() : null);


        return "evento/comprar/paso1";



    }

    @PostMapping("/comprar/paso2")
    public String postPAso2(Model model, @ModelAttribute PostPaso2DTO postPaso2DTO , HttpSession httpSession){

        log.info("postPaso2 {}" , postPaso2DTO);

        var eventoBd = eventoService.findById(postPaso2DTO.getEventoId());

        httpSession.setAttribute("evento" , eventoBd);
        httpSession.setAttribute("comprarEntradas" , ComprarEntrada.builder().numero_entradas(postPaso2DTO.getCantidadEntradas()).build());

        model.addAttribute("evento" ,eventoBd);

        return "evento/comprar/paso2";
    }
}
