package com.example.gestion_oportunidades.controller;

import com.example.gestion_oportunidades.model.Asistencia;
import com.example.gestion_oportunidades.service.AsistenciaService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/asistencias")
public class AsistenciaController {

    private final AsistenciaService asistenciaService;

    public AsistenciaController(AsistenciaService asistenciaService) {
        this.asistenciaService = asistenciaService;
    }

    // Confirmar asistencia a un evento.
    @PostMapping
    public ResponseEntity<?> confirmarAsistencia(
            @RequestBody Map<String, String> datos) {

        try {
            String eventoId = datos.get("eventoId");
            String usuarioCorreo = datos.get("usuarioCorreo");

            Asistencia asistencia =
                    asistenciaService.confirmarAsistencia(
                            eventoId,
                            usuarioCorreo
                    );

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(asistencia);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", e.getMessage()));

        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("mensaje", e.getMessage()));
        }
    }

    // Consultar las asistencias de un usuario.
    @GetMapping("/usuario/{correo}")
    public ResponseEntity<List<Asistencia>> obtenerAsistencias(
            @PathVariable String correo) {

        return ResponseEntity.ok(
                asistenciaService.obtenerAsistenciasPorUsuario(correo)
        );
    }

    // Comprobar si el usuario ya confirmó un evento.
    @GetMapping("/evento/{eventoId}/usuario/{correo}")
    public ResponseEntity<Map<String, Boolean>> verificarAsistencia(
            @PathVariable String eventoId,
            @PathVariable String correo) {

        boolean confirmada =
                asistenciaService.yaConfirmo(eventoId, correo);

        return ResponseEntity.ok(
                Map.of("confirmada", confirmada)
        );
    }

    // Cancelar asistencia a un evento.
    @DeleteMapping("/evento/{eventoId}/usuario/{correo}")
    public ResponseEntity<?> cancelarAsistencia(
            @PathVariable String eventoId,
            @PathVariable String correo) {

        try {
            boolean eliminada =
                    asistenciaService.cancelarAsistencia(
                            eventoId,
                            correo
                    );

            if (!eliminada) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of(
                                "mensaje",
                                "No existe una asistencia confirmada para este evento."
                        ));
            }

            return ResponseEntity.noContent().build();

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", e.getMessage()));
        }
    }
}