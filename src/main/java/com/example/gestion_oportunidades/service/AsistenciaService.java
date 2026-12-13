package com.example.gestion_oportunidades.service;

import com.example.gestion_oportunidades.model.Asistencia;
import com.example.gestion_oportunidades.repository.AsistenciaRepository;
import com.example.gestion_oportunidades.repository.EventoRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class AsistenciaService {

    private final AsistenciaRepository asistenciaRepository;
    private final EventoRepository eventoRepository;

    public AsistenciaService(
            AsistenciaRepository asistenciaRepository,
            EventoRepository eventoRepository) {

        this.asistenciaRepository = asistenciaRepository;
        this.eventoRepository = eventoRepository;
    }

    // Confirmar asistencia a un evento.
    public Asistencia confirmarAsistencia(
            String eventoId,
            String usuarioCorreo) {

        if (eventoId == null || eventoId.isBlank()) {
            throw new IllegalArgumentException(
                    "El identificador del evento es obligatorio."
            );
        }

        if (usuarioCorreo == null || usuarioCorreo.isBlank()) {
            throw new IllegalArgumentException(
                    "El correo del usuario es obligatorio."
            );
        }

        String correo = usuarioCorreo.trim().toLowerCase();

        if (!eventoRepository.existsById(eventoId)) {
            throw new IllegalArgumentException(
                    "El evento no existe."
            );
        }

        if (asistenciaRepository
                .findByEventoIdAndUsuarioCorreo(eventoId, correo)
                .isPresent()) {

            throw new IllegalStateException(
                    "Ya confirmaste tu asistencia a este evento."
            );
        }

        Asistencia asistencia = new Asistencia();

        asistencia.setEventoId(eventoId);
        asistencia.setUsuarioCorreo(correo);
        asistencia.setFechaConfirmacion(Instant.now());
        asistencia.setEstado("CONFIRMADA");

        return asistenciaRepository.save(asistencia);
    }

    // Consultar las asistencias de un usuario.
    public List<Asistencia> obtenerAsistenciasPorUsuario(
            String usuarioCorreo) {

        if (usuarioCorreo == null || usuarioCorreo.isBlank()) {
            throw new IllegalArgumentException(
                    "El correo del usuario es obligatorio."
            );
        }

        return asistenciaRepository.findByUsuarioCorreo(
                usuarioCorreo.trim().toLowerCase()
        );
    }

    // Comprobar si un usuario confirmó un evento.
    public boolean yaConfirmo(
            String eventoId,
            String usuarioCorreo) {

        if (eventoId == null || eventoId.isBlank()
                || usuarioCorreo == null || usuarioCorreo.isBlank()) {
            return false;
        }

        return asistenciaRepository
                .findByEventoIdAndUsuarioCorreo(
                        eventoId,
                        usuarioCorreo.trim().toLowerCase()
                )
                .isPresent();
    }

    // Cancelar asistencia y eliminar el registro de MongoDB.
    public boolean cancelarAsistencia(
            String eventoId,
            String usuarioCorreo) {

        if (eventoId == null || eventoId.isBlank()) {
            throw new IllegalArgumentException(
                    "El identificador del evento es obligatorio."
            );
        }

        if (usuarioCorreo == null || usuarioCorreo.isBlank()) {
            throw new IllegalArgumentException(
                    "El correo del usuario es obligatorio."
            );
        }

        long eliminadas =
                asistenciaRepository.deleteByEventoIdAndUsuarioCorreo(
                        eventoId,
                        usuarioCorreo.trim().toLowerCase()
                );

        return eliminadas > 0;
    }
}
