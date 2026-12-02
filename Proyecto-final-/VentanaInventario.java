/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinalPOO_202602;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaInventario extends JFrame implements ActionListener {
    private GestionPedidos gestion;

    private JTextField txtCodigo, txtCantidad;
    private JButton btnReponer, btnActualizar;
    private JLabel lblTotal;
    private DefaultTableModel modelo;
    private JTable tabla;

    public VentanaInventario(GestionPedidos gestion) {
        this.gestion = gestion;

        setTitle("Gestion de Inventario");
        setSize(620, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // Formulario para reponer stock
        JPanel pForm = new JPanel(new GridLayout(2, 2, 5, 8));
        pForm.setBorder(BorderFactory.createEmptyBorder(10, 20, 5, 200));
        txtCodigo = new JTextField();
        txtCantidad = new JTextField();
        pForm.add(new JLabel("Codigo"));
        pForm.add(txtCodigo);
        pForm.add(new JLabel("Cantidad a reponer"));
        pForm.add(txtCantidad);

        JPanel pBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        btnReponer = new JButton("Reponer stock");
        btnActualizar = new JButton("Actualizar tabla");
        btnReponer.addActionListener(this);
        btnActualizar.addActionListener(this);
        pBotones.add(btnReponer);
        pBotones.add(btnActualizar);

        JPanel pNorte = new JPanel(new BorderLayout());
        pNorte.add(pForm, BorderLayout.CENTER);
        pNorte.add(pBotones, BorderLayout.SOUTH);
        add(pNorte, BorderLayout.NORTH);

        // Tabla
        String[] columnas = { "Codigo", "Insumo", "Stock", "Precio", "Valor en stock" };
        modelo = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modelo);
        tabla.setEnabled(false);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder("Stock actual"));
        add(scroll, BorderLayout.CENTER);

        lblTotal = new JLabel();
        lblTotal.setBorder(BorderFactory.createEmptyBorder(0, 20, 10, 0));
        add(lblTotal, BorderLayout.SOUTH);

        cargarTabla();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();
        try {
            if (origen == btnReponer) {
                gestion.getInventario().reponer(txtCodigo.getText().trim(),
                        Integer.parseInt(txtCantidad.getText().trim()));
                txtCodigo.setText("");
                txtCantidad.setText("");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese una cantidad numerica valida.",
                    "Dato incorrecto", JOptionPane.WARNING_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Operacion no permitida", JOptionPane.ERROR_MESSAGE);
        }
        cargarTabla();
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        double totalValor = 0;
        Insumo[] stock = gestion.getInventario().getStock();
        for (int i = 0; i < gestion.getInventario().getCantidadInsumos(); i++) {
            double valor = stock[i].getCantidad() * stock[i].getPrecio();
            totalValor = totalValor + valor;
            Object[] fila = { stock[i].getCodigo(), stock[i].getNombre(),
                    stock[i].getCantidad(), stock[i].getPrecio(), valor };
            modelo.addRow(fila);
        }
        lblTotal.setText("Valor total del inventario: " + totalValor);
    }
}