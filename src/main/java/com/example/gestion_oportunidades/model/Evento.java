package com.example.gestion_oportunidades.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "eventos")
public class Evento {

    @Id
    private String id;

    // Información general
    private String nombre;
    private String tipo;
    private String descripcion;

    // Fechas y horario
    private String fechaInicio;
    private String fechaTermino;
    private String horario;

    // Ubicación
    private String ubicacion;
    private String comuna;
    private String region;

    // Organización responsable
    private Integer organizacionId;

    // Información del público
    private String publicoObjetivo = "";
    private String publicoEsperado = "";
    private Integer cantidadEstimadaAsistentes;

    // Condiciones de participación
    private String condicionesParticipacion = "";
    private String requisitos = "";

    // Información comercial
    private String costosReferenciales = "";
    private String espaciosDisponibles = "";

    // Información adicional
    private String observaciones = "";

    public Evento() {
    }

    // Getters y Setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaTermino() {
        return fechaTermino;
    }

    public void setFechaTermino(String fechaTermino) {
        this.fechaTermino = fechaTermino;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public Integer getOrganizacionId() {
        return organizacionId;
    }

    public void setOrganizacionId(Integer organizacionId) {
        this.organizacionId = organizacionId;
    }

    public String getPublicoObjetivo() {
        return publicoObjetivo;
    }

    public void setPublicoObjetivo(String publicoObjetivo) {
        this.publicoObjetivo = publicoObjetivo;
    }

    public String getPublicoEsperado() {
        return publicoEsperado;
    }

    public void setPublicoEsperado(String publicoEsperado) {
        this.publicoEsperado = publicoEsperado;
    }

    public Integer getCantidadEstimadaAsistentes() {
        return cantidadEstimadaAsistentes;
    }

    public void setCantidadEstimadaAsistentes(Integer cantidadEstimadaAsistentes) {
        this.cantidadEstimadaAsistentes = cantidadEstimadaAsistentes;
    }

    public String getCondicionesParticipacion() {
        return condicionesParticipacion;
    }

    public void setCondicionesParticipacion(String condicionesParticipacion) {
        this.condicionesParticipacion = condicionesParticipacion;
    }

    public String getRequisitos() {
        return requisitos;
    }

    public void setRequisitos(String requisitos) {
        this.requisitos = requisitos;
    }

    public String getCostosReferenciales() {
        return costosReferenciales;
    }

    public void setCostosReferenciales(String costosReferenciales) {
        this.costosReferenciales = costosReferenciales;
    }

    public String getEspaciosDisponibles() {
        return espaciosDisponibles;
    }

    public void setEspaciosDisponibles(String espaciosDisponibles) {
        this.espaciosDisponibles = espaciosDisponibles;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}