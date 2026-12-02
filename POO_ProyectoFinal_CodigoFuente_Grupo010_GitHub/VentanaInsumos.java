/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinalPOO_202602;

/**
 *
 * @author LUIS
 */
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaInsumos extends JFrame implements ActionListener {
    private GestionPedidos gestion;

    private JTextField txtCodigo, txtNombre, txtCantidad, txtPrecio;
    private JButton btnRegistrar, btnBuscar, btnLimpiar;
    private DefaultTableModel modelo;
    private JTable tabla;

    public VentanaInsumos(GestionPedidos gestion) {
        this.gestion = gestion;

        setTitle("Gestion de Insumos");
        setSize(620, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // Formulario (etiqueta + campo)
        JPanel pForm = new JPanel(new GridLayout(4, 2, 5, 8));
        pForm.setBorder(BorderFactory.createEmptyBorder(10, 20, 5, 200));
        txtCodigo = new JTextField();
        txtNombre = new JTextField();
        txtCantidad = new JTextField();
        txtPrecio = new JTextField();
        pForm.add(new JLabel("Codigo"));
        pForm.add(txtCodigo);
        pForm.add(new JLabel("Nombre"));
        pForm.add(txtNombre);
        pForm.add(new JLabel("Cantidad"));
        pForm.add(txtCantidad);
        pForm.add(new JLabel("Precio"));
        pForm.add(txtPrecio);

        // Botones
        JPanel pBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        btnRegistrar = new JButton("Registrar");
        btnBuscar = new JButton("Buscar por codigo");
        btnLimpiar = new JButton("Limpiar");
        btnRegistrar.addActionListener(this);
        btnBuscar.addActionListener(this);
        btnLimpiar.addActionListener(this);
        pBotones.add(btnRegistrar);
        pBotones.add(btnBuscar);
        pBotones.add(btnLimpiar);

        JPanel pNorte = new JPanel(new BorderLayout());
        pNorte.add(pForm, BorderLayout.CENTER);
        pNorte.add(pBotones, BorderLayout.SOUTH);
        add(pNorte, BorderLayout.NORTH);

        // Tabla
        String[] columnas = { "Codigo", "Nombre", "Cantidad", "Precio" };
        modelo = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modelo);
        tabla.setEnabled(false);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder("Insumos registrados"));
        add(scroll, BorderLayout.CENTER);

        cargarTabla();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();
        try {
            if (origen == btnRegistrar) {
                String codigo = txtCodigo.getText().trim();
                String nombre = txtNombre.getText().trim();
                if (codigo.isEmpty() || nombre.isEmpty()) {
                    throw new IllegalArgumentException("El codigo y el nombre son obligatorios.");
                }
                int cantidad = Integer.parseInt(txtCantidad.getText().trim());
                double precio = Double.parseDouble(txtPrecio.getText().trim());
                gestion.getInventario().registrar(new Insumo(codigo, nombre, cantidad, precio));
                limpiar();
            } else if (origen == btnBuscar) {
                Insumo insumo = gestion.getInventario().buscarPorCodigo(txtCodigo.getText().trim());
                if (insumo == null) {
                    JOptionPane.showMessageDialog(this, "No se encontro el insumo.");
                } else {
                    txtNombre.setText(insumo.getNombre());
                    txtCantidad.setText(String.valueOf(insumo.getCantidad()));
                    txtPrecio.setText(String.valueOf(insumo.getPrecio()));
                }
            } else if (origen == btnLimpiar) {
                limpiar();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese valores numericos validos en cantidad y precio.",
                    "Dato incorrecto", JOptionPane.WARNING_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Operacion no permitida", JOptionPane.ERROR_MESSAGE);
        }
        cargarTabla();
    }

    private void limpiar() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtCantidad.setText("");
        txtPrecio.setText("");
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        Insumo[] stock = gestion.getInventario().getStock();
        for (int i = 0; i < gestion.getInventario().getCantidadInsumos(); i++) {
            Object[] fila = { stock[i].getCodigo(), stock[i].getNombre(),
                    stock[i].getCantidad(), stock[i].getPrecio() };
            modelo.addRow(fila);
        }
    }
}