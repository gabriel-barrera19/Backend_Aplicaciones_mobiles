package com.example.gestion_oportunidades.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "asistencias")
@CompoundIndex(
        name = "evento_usuario_unico",
        def = "{'eventoId': 1, 'usuarioCorreo': 1}",
        unique = true
)
public class Asistencia {

    @Id
    private String id;

    private String eventoId;
    private String usuarioCorreo;
    private Instant fechaConfirmacion;
    private String estado;

    public Asistencia() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEventoId() {
        return eventoId;
    }

    public void setEventoId(String eventoId) {
        this.eventoId = eventoId;
    }

    public String getUsuarioCorreo() {
        return usuarioCorreo;
    }

    public void setUsuarioCorreo(String usuarioCorreo) {
        this.usuarioCorreo = usuarioCorreo;
    }

    public Instant getFechaConfirmacion() {
        return fechaConfirmacion;
    }

    public void setFechaConfirmacion(Instant fechaConfirmacion) {
        this.fechaConfirmacion = fechaConfirmacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}