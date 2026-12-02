/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinalPOO_202602;

import java.time.LocalDateTime;

public class CambioEstado {
    private Estado anterior;
    private Estado nuevo;
    private Rol responsable;
    private LocalDateTime fecha;
    private String detalle;

    public CambioEstado(Estado anterior, Estado nuevo, Rol responsable, String detalle) {
        this.anterior = anterior;
        this.nuevo = nuevo;
        this.responsable = responsable;
        this.fecha = LocalDateTime.now();
        this.detalle = detalle;
    }

    public Estado getAnterior() {
        return anterior;
    }

    public void setAnterior(Estado anterior) {
        this.anterior = anterior;
    }

    public Estado getNuevo() {
        return nuevo;
    }

    public void setNuevo(Estado nuevo) {
        this.nuevo = nuevo;
    }

    public Rol getResponsable() {
        return responsable;
    }

    public void setResponsable(Rol responsable) {
        this.responsable = responsable;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    @Override
    public String toString() {
        return fecha + " | " + anterior + " -> " + nuevo
                + " | " + responsable + " | " + detalle;
    }
}
