/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinalPOO_202602;

public enum Estado {
    PENDIENTE,
    CONFIRMADO,
    EN_CORTE,
    EN_CONFECCION,
    EN_ACABADO,
    LISTO_PARA_DESPACHO,
    ENTREGADO,
    CANCELADO;

    public boolean esFinal() {
        return this == ENTREGADO || this == CANCELADO;
    }
}
