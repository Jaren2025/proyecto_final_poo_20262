/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinalPOO_202602;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaPrincipal extends JFrame implements ActionListener {
    private GestionPedidos gestion;
    private JButton btnInsumos, btnInventario, btnPedidos, btnPrendas, btnEstadosRoles, btnSalir;

    public VentanaPrincipal(GestionPedidos gestion) {
        this.gestion = gestion;

        setTitle("Sistema de Confeccion - Menu principal");
        setSize(380, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitulo = new JLabel("Gestion de Pedidos de Confeccion", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(0, 1, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 40, 20, 40));

        btnInsumos = new JButton("Gestion de Insumos");
        btnInventario = new JButton("Gestion de Inventario");
        btnPedidos = new JButton("Gestion de Pedidos");
        btnPrendas = new JButton("Prendas defectuosas (control de calidad)");
        btnEstadosRoles = new JButton("Consulta de Estados y Roles");
        btnSalir = new JButton("Salir");

        JButton[] botones = { btnInsumos, btnInventario, btnPedidos, btnPrendas, btnEstadosRoles, btnSalir };
        for (int i = 0; i < botones.length; i++) {
            botones[i].addActionListener(this);
            panel.add(botones[i]);
        }
        add(panel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();
        if (origen == btnInsumos) {
            new VentanaInsumos(gestion).setVisible(true);
        } else if (origen == btnInventario) {
            new VentanaInventario(gestion).setVisible(true);
        } else if (origen == btnPedidos) {
            new VentanaPedidos(gestion).setVisible(true);
        } else if (origen == btnPrendas) {
            new VentanaPrendasDefectuosas(gestion).setVisible(true);
        } else if (origen == btnEstadosRoles) {
            new VentanaEstadosRoles().setVisible(true);
        } else if (origen == btnSalir) {
            System.exit(0);
        }
    }
}