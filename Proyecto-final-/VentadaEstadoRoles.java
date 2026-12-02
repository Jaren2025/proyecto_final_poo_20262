/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinalPOO_202602;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

// Ventana de solo consulta: Estado y Rol son enum (valores fijos)
public class VentanaEstadosRoles extends JFrame {

    public VentanaEstadosRoles() {
        setTitle("Consulta de Estados y Roles");
        setSize(760, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(2, 1, 8, 8));

        // ----- Estados -----
        String[] descripciones = {
                "Pedido creado, falta el adelanto del 50%",
                "Adelanto registrado por el Ejecutivo",
                "Corte iniciado; se descuentan tela e insumos",
                "En confeccion (tambien al rehacer prendas defectuosas)",
                "En estampado o bordado",
                "Todas las prendas aprobadas en control de calidad",
                "Pedido entregado al cliente",
                "Pedido cancelado (adelanto devuelto o retenido)"
        };
        Estado[] estados = Estado.values();
        DefaultTableModel modeloEstados = new DefaultTableModel(
                new String[] { "Estado", "Descripcion", "Es final" }, 0);
        for (int i = 0; i < estados.length; i++) {
            Object[] fila = { estados[i], descripciones[i], estados[i].esFinal() ? "Si" : "No" };
            modeloEstados.addRow(fila);
        }
        JTable tablaEstados = new JTable(modeloEstados);
        tablaEstados.setEnabled(false);
        JScrollPane scroll1 = new JScrollPane(tablaEstados);
        scroll1.setBorder(BorderFactory.createTitledBorder("Estados del pedido"));

        // ----- Roles -----
        String[] permisos = {
                "Confirmar el pedido registrando el adelanto del 50%",
                "Iniciar corte, registrar confeccion, acabado, control de calidad y entrega"
        };
        Rol[] roles = Rol.values();
        DefaultTableModel modeloRoles = new DefaultTableModel(
                new String[] { "Rol", "Acciones permitidas" }, 0);
        for (int i = 0; i < roles.length; i++) {
            Object[] fila = { roles[i], permisos[i] };
            modeloRoles.addRow(fila);
        }
        JTable tablaRoles = new JTable(modeloRoles);
        tablaRoles.setEnabled(false);
        JScrollPane scroll2 = new JScrollPane(tablaRoles);
        scroll2.setBorder(BorderFactory.createTitledBorder("Roles del sistema"));

        add(scroll1);
        add(scroll2);
    }
}