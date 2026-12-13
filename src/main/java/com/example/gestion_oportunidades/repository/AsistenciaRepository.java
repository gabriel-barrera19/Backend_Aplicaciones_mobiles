package com.example.gestion_oportunidades.repository;

import com.example.gestion_oportunidades.model.Asistencia;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface AsistenciaRepository
        extends MongoRepository<Asistencia, String> {

    Optional<Asistencia> findByEventoIdAndUsuarioCorreo(
            String eventoId,
            String usuarioCorreo
    );

    List<Asistencia> findByUsuarioCorreo(String usuarioCorreo);

    // Elimina la asistencia de un usuario para un evento.
    long deleteByEventoIdAndUsuarioCorreo(
            String eventoId,
            String usuarioCorreo
    );
}