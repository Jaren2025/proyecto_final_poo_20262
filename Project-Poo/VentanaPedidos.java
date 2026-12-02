/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinalPOO_202602;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class VentanaPedidos extends JFrame implements ActionListener, ListSelectionListener {
    private GestionPedidos gestion;

    // Registro de pedido
    private JTextField txtId, txtCliente, txtTotal, txtCant1, txtCant2;
    private JCheckBox chkAcabado;
    private JComboBox<String> cmbInsumo1, cmbInsumo2;
    private JButton btnRegistrar;

    // Acciones
    private JComboBox<Rol> cmbRol;
    private JTextField txtAdelanto;
    private JButton btnConfirmar, btnCorte, btnConfeccion, btnAcabado, btnEntregar, btnCancelar;

    // Tablas
    private DefaultTableModel modeloPedidos, modeloHistorial;
    private JTable tablaPedidos, tablaHistorial;
    private JLabel lblEstado;

    public VentanaPedidos(GestionPedidos gestion) {
        this.gestion = gestion;

        setTitle("Gestion de Pedidos");
        setSize(1150, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        add(crearPanelNorte(), BorderLayout.NORTH);
        add(crearPanelCentro(), BorderLayout.CENTER);
        add(crearPanelEste(), BorderLayout.EAST);

        JLabel lblNota = new JLabel("  Nota: el control de calidad se registra en la ventana "
                + "\"Prendas defectuosas\".");
        add(lblNota, BorderLayout.SOUTH);

        // Cargar datos iniciales
        recargarCombo(cmbInsumo1);
        recargarCombo(cmbInsumo2);
        if (cmbInsumo2.getItemCount() > 1) {
            cmbInsumo2.setSelectedIndex(1);
        }
        cargarPedidos();

        tablaPedidos.getSelectionModel().addListSelectionListener(this);

        // Al volver a esta ventana, se actualizan los insumos disponibles
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowActivated(WindowEvent e) {
                recargarCombo(cmbInsumo1);
                recargarCombo(cmbInsumo2);
            }
        });
    }

    // ================= Construccion de la interfaz =================

    private JPanel crearPanelNorte() {
        JPanel panel = new JPanel(new GridLayout(2, 1));
        panel.setBorder(BorderFactory.createTitledBorder("Registrar pedido"));

        JPanel fila1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtId = new JTextField("P-001", 6);
        txtCliente = new JTextField("Cliente SAC", 12);
        txtTotal = new JTextField("2000", 6);
        chkAcabado = new JCheckBox("Incluye estampado/bordado", true);
        fila1.add(new JLabel("ID"));
        fila1.add(txtId);
        fila1.add(new JLabel("Cliente"));
        fila1.add(txtCliente);
        fila1.add(new JLabel("Total"));
        fila1.add(txtTotal);
        fila1.add(chkAcabado);

        JPanel fila2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        cmbInsumo1 = new JComboBox<String>();
        cmbInsumo2 = new JComboBox<String>();
        txtCant1 = new JTextField("40", 4);
        txtCant2 = new JTextField("5", 4);
        btnRegistrar = new JButton("Registrar pedido");
        btnRegistrar.addActionListener(this);
        fila2.add(new JLabel("Insumo 1"));
        fila2.add(cmbInsumo1);
        fila2.add(new JLabel("Cantidad"));
        fila2.add(txtCant1);
        fila2.add(new JLabel("Insumo 2"));
        fila2.add(cmbInsumo2);
        fila2.add(new JLabel("Cantidad"));
        fila2.add(txtCant2);
        fila2.add(btnRegistrar);

        panel.add(fila1);
        panel.add(fila2);
        return panel;
    }

    private JPanel crearPanelCentro() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 5, 5));

        String[] colPedidos = { "ID", "Cliente", "Total", "Estado", "Adelanto" };
        modeloPedidos = new DefaultTableModel(colPedidos, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tablaPedidos = new JTable(modeloPedidos);
        tablaPedidos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll1 = new JScrollPane(tablaPedidos);
        scroll1.setBorder(BorderFactory.createTitledBorder("Pedidos (seleccione uno)"));

        String[] colHistorial = { "Fecha", "Anterior", "Nuevo", "Responsable", "Detalle" };
        modeloHistorial = new DefaultTableModel(colHistorial, 0);
        tablaHistorial = new JTable(modeloHistorial);
        tablaHistorial.setEnabled(false);
        JScrollPane scroll2 = new JScrollPane(tablaHistorial);
        lblEstado = new JLabel();
        scroll2.setBorder(BorderFactory.createTitledBorder("Historial de cambios"));

        JPanel pAbajo = new JPanel(new BorderLayout());
        pAbajo.add(lblEstado, BorderLayout.NORTH);
        pAbajo.add(scroll2, BorderLayout.CENTER);

        panel.add(scroll1);
        panel.add(pAbajo);
        return panel;
    }

    private JPanel crearPanelEste() {
        JPanel panel = new JPanel(new GridLayout(0, 1, 4, 4));
        panel.setBorder(BorderFactory.createTitledBorder("Acciones sobre el pedido"));
        panel.setPreferredSize(new Dimension(230, 0));

        cmbRol = new JComboBox<Rol>(Rol.values());
        txtAdelanto = new JTextField("1000");
        btnConfirmar = new JButton("1. Confirmar (adelanto)");
        btnCorte = new JButton("2. Iniciar corte");
        btnConfeccion = new JButton("3. Registrar confeccion");
        btnAcabado = new JButton("4. Registrar acabado");
        btnEntregar = new JButton("5. Entregar pedido");
        btnCancelar = new JButton("Cancelar pedido");

        JButton[] botones = { btnConfirmar, btnCorte, btnConfeccion, btnAcabado, btnEntregar, btnCancelar };
        for (int i = 0; i < botones.length; i++) {
            botones[i].addActionListener(this);
        }

        panel.add(new JLabel("Rol que realiza la accion"));
        panel.add(cmbRol);
        panel.add(new JLabel("Adelanto"));
        panel.add(txtAdelanto);
        panel.add(btnConfirmar);
        panel.add(btnCorte);
        panel.add(btnConfeccion);
        panel.add(btnAcabado);
        panel.add(btnEntregar);
        panel.add(btnCancelar);
        return panel;
    }

    // ================= Eventos =================

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();
        Rol rol = (Rol) cmbRol.getSelectedItem();

        try {
            if (origen == btnRegistrar) {
                registrarPedido();
            } else {
                String id = idSeleccionado();
                if (origen == btnConfirmar) {
                    gestion.confirmarPedido(id, rol, Double.parseDouble(txtAdelanto.getText().trim()));
                } else if (origen == btnCorte) {
                    gestion.iniciarCorte(id, rol);
                } else if (origen == btnConfeccion) {
                    gestion.registrarConfeccion(id, rol);
                } else if (origen == btnAcabado) {
                    gestion.registrarAcabado(id, rol);
                } else if (origen == btnEntregar) {
                    gestion.entregarPedido(id, rol);
                } else if (origen == btnCancelar) {
                    gestion.cancelarPedido(id, rol);
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese valores numericos validos.",
                    "Dato incorrecto", JOptionPane.WARNING_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Operacion no permitida", JOptionPane.ERROR_MESSAGE);
        }

        cargarPedidos();
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting()) {
            cargarHistorial();
        }
    }

    private void registrarPedido() {
        String id = txtId.getText().trim();
        String cliente = txtCliente.getText().trim();
        if (id.isEmpty() || cliente.isEmpty()) {
            throw new IllegalArgumentException("El ID y el cliente son obligatorios.");
        }
        double total = Double.parseDouble(txtTotal.getText().trim());
        if (total <= 0) {
            throw new IllegalArgumentException("El total debe ser mayor que 0.");
        }

        Object insumo1 = cmbInsumo1.getSelectedItem();
        Object insumo2 = cmbInsumo2.getSelectedItem();
        if (insumo1 == null || insumo2 == null) {
            throw new IllegalStateException("Registre al menos dos insumos en el inventario.");
        }
        if (insumo1.equals(insumo2)) {
            throw new IllegalArgumentException("Elija dos insumos distintos.");
        }
        int cant1 = Integer.parseInt(txtCant1.getText().trim());
        int cant2 = Integer.parseInt(txtCant2.getText().trim());
        if (cant1 <= 0 || cant2 <= 0) {
            throw new IllegalArgumentException("Las cantidades deben ser mayores que 0.");
        }

        Insumo[] insumos = new Insumo[2];
        insumos[0] = new Insumo(insumo1.toString(), cant1);
        insumos[1] = new Insumo(insumo2.toString(), cant2);

        gestion.registrarPedido(new Pedido(id, cliente, total, chkAcabado.isSelected(), insumos));
    }

    private String idSeleccionado() {
        int fila = tablaPedidos.getSelectedRow();
        if (fila < 0) {
            throw new IllegalStateException("Seleccione un pedido de la tabla.");
        }
        return (String) modeloPedidos.getValueAt(fila, 0);
    }

    // ================= Actualizar pantalla =================

    private void recargarCombo(JComboBox<String> combo) {
        Object seleccionado = combo.getSelectedItem();
        combo.removeAllItems();
        Insumo[] stock = gestion.getInventario().getStock();
        for (int i = 0; i < gestion.getInventario().getCantidadInsumos(); i++) {
            combo.addItem(stock[i].getNombre());
        }
        if (seleccionado != null) {
            combo.setSelectedItem(seleccionado);
        }
    }

    private void cargarPedidos() {
        int filaSeleccionada = tablaPedidos.getSelectedRow();
        modeloPedidos.setRowCount(0);
        Pedido[] pedidos = gestion.getPedidos();
        for (int i = 0; i < gestion.getTotalPedidos(); i++) {
            String textoAdelanto = String.valueOf(pedidos[i].getAdelanto());
            if (pedidos[i].isAdelantoRetenido()) {
                textoAdelanto = textoAdelanto + " (RETENIDO)";
            } else if (pedidos[i].isAdelantoDevuelto()) {
                textoAdelanto = textoAdelanto + " (DEVUELTO)";
            }
            Object[] fila = { pedidos[i].getId(), pedidos[i].getCliente(),
                    pedidos[i].getTotal(), pedidos[i].getEstado(), textoAdelanto };
            modeloPedidos.addRow(fila);
        }
        if (filaSeleccionada >= 0 && filaSeleccionada < modeloPedidos.getRowCount()) {
            tablaPedidos.setRowSelectionInterval(filaSeleccionada, filaSeleccionada);
        }
        cargarHistorial();
    }

    private void cargarHistorial() {
        modeloHistorial.setRowCount(0);
        int fila = tablaPedidos.getSelectedRow();
        if (fila < 0 || fila >= modeloPedidos.getRowCount()) {
            lblEstado.setText("Seleccione un pedido para ver su historial.");
            return;
        }
        Pedido pedido = gestion.buscarPedido((String) modeloPedidos.getValueAt(fila, 0));
        lblEstado.setText("Pedido " + pedido.getId() + " - Estado actual: " + pedido.getEstado());
        for (int i = 0; i < pedido.getTotalCambios(); i++) {
            CambioEstado c = pedido.getHistorial()[i];
            Object[] filaHistorial = { c.getFecha().toString(), c.getAnterior(), c.getNuevo(),
                    c.getResponsable(), c.getDetalle() };
            modeloHistorial.addRow(filaHistorial);
        }
    }
}