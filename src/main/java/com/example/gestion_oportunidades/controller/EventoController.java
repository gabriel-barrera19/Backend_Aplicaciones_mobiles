package com.example.gestion_oportunidades.controller;

import com.example.gestion_oportunidades.model.Evento;
import com.example.gestion_oportunidades.service.EventoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/eventos")
public class EventoController {

    private final EventoService eventoService;

    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    // Consultar todos los eventos
    @GetMapping
    public List<Evento> mostrarEventos() {
        return eventoService.obtenerEventos();
    }

    // Registrar un nuevo evento
    @PostMapping
    public Evento registrarEvento(@RequestBody Evento evento) {
        return eventoService.guardarEvento(evento);
    }
}