package com.example.gestion_oportunidades.service;

import com.example.gestion_oportunidades.model.Evento;
import com.example.gestion_oportunidades.repository.EventoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventoService {

    private final EventoRepository eventoRepository;

    public EventoService(EventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }

    // Obtener todos los eventos
    public List<Evento> obtenerEventos() {
        return eventoRepository.findAll();
    }

    // Registrar un nuevo evento en MongoDB
    public Evento guardarEvento(Evento evento) {
        return eventoRepository.save(evento);
    }
}
