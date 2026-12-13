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

    // Obtener todos los eventos almacenados en MongoDB
    public List<Evento> obtenerEventos() {
        return eventoRepository.findAll();
    }
}
