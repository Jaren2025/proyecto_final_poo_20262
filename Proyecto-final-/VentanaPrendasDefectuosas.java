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
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class VentanaPrendasDefectuosas extends JFrame implements ActionListener {
    private GestionPedidos gestion;

    // Lista temporal del control de calidad en curso (arreglo con contador)
    private PrendaDefectuosa[] lista;
    private int cantidadLista;

    private JComboBox<String> cmbPedido;
    private JComboBox<Rol> cmbRol;
    private JTextField txtTalla, txtCantidad;
    private JButton btnAgregar, btnQuitarTodo, btnRegistrarControl, btnAprobadas;
    private JLabel lblEstado;
    private DefaultTableModel modeloLista, modeloRehacer;
    private JTable tablaLista, tablaRehacer;

    public VentanaPrendasDefectuosas(GestionPedidos gestion) {
        this.gestion = gestion;
        this.lista = new PrendaDefectuosa[20];
        this.cantidadLista = 0;

        setTitle("Prendas defectuosas - Control de calidad");
        setSize(700, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // Formulario
        JPanel pForm = new JPanel(new GridLayout(4, 2, 5, 8));
        pForm.setBorder(BorderFactory.createEmptyBorder(10, 20, 5, 200));
        cmbPedido = new JComboBox<String>();
        cmbRol = new JComboBox<Rol>(Rol.values());
        cmbRol.setSelectedItem(Rol.JEFE_PRODUCCION);
        txtTalla = new JTextField();
        txtCantidad = new JTextField();
        pForm.add(new JLabel("Pedido"));
        pForm.add(cmbPedido);
        pForm.add(new JLabel("Rol"));
        pForm.add(cmbRol);
        pForm.add(new JLabel("Talla"));
        pForm.add(txtTalla);
        pForm.add(new JLabel("Cantidad defectuosa"));
        pForm.add(txtCantidad);

        // Botones
        JPanel pBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        btnAgregar = new JButton("Agregar talla");
        btnQuitarTodo = new JButton("Vaciar lista");
        btnRegistrarControl = new JButton("Registrar control con defectuosas");
        btnAprobadas = new JButton("Todas aprobadas");
        JButton[] botones = { btnAgregar, btnQuitarTodo, btnRegistrarControl, btnAprobadas };
        for (int i = 0; i < botones.length; i++) {
            botones[i].addActionListener(this);
            pBotones.add(botones[i]);
        }

        lblEstado = new JLabel("  Seleccione un pedido.");
        lblEstado.setFont(new Font("SansSerif", Font.BOLD, 13));

        JPanel pNorte = new JPanel(new BorderLayout());
        pNorte.add(pForm, BorderLayout.NORTH);
        pNorte.add(pBotones, BorderLayout.CENTER);
        pNorte.add(lblEstado, BorderLayout.SOUTH);
        add(pNorte, BorderLayout.NORTH);

        // Tablas
        modeloLista = new DefaultTableModel(new String[] { "Talla", "Cantidad" }, 0);
        tablaLista = new JTable(modeloLista);
        tablaLista.setEnabled(false);
        JScrollPane scroll1 = new JScrollPane(tablaLista);
        scroll1.setBorder(BorderFactory.createTitledBorder("Defectuosas del control en curso"));

        modeloRehacer = new DefaultTableModel(new String[] { "Talla", "Cantidad" }, 0);
        tablaRehacer = new JTable(modeloRehacer);
        tablaRehacer.setEnabled(false);
        JScrollPane scroll2 = new JScrollPane(tablaRehacer);
        scroll2.setBorder(BorderFactory.createTitledBorder("Por rehacer (ultimo control del pedido)"));

        JPanel pCentro = new JPanel(new GridLayout(1, 2, 8, 8));
        pCentro.add(scroll1);
        pCentro.add(scroll2);
        add(pCentro, BorderLayout.CENTER);

        // Datos iniciales
        recargarPedidos();
        cargarPorRehacer();
        cmbPedido.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowActivated(WindowEvent e) {
                recargarPedidos();
                cargarPorRehacer();
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();

        if (origen == cmbPedido) {
            cargarPorRehacer();
            return;
        }

        Rol rol = (Rol) cmbRol.getSelectedItem();
        try {
            if (origen == btnAgregar) {
                String talla = txtTalla.getText().trim();
                if (talla.isEmpty()) {
                    throw new IllegalArgumentException("Ingrese la talla.");
                }
                int cantidad = Integer.parseInt(txtCantidad.getText().trim());
                if (cantidad <= 0) {
                    throw new IllegalArgumentException("La cantidad debe ser mayor que 0.");
                }
                if (cantidadLista >= lista.length) {
                    throw new IllegalStateException("La lista de tallas esta llena.");
                }
                lista[cantidadLista] = new PrendaDefectuosa(talla, cantidad);
                cantidadLista++;
                txtTalla.setText("");
                txtCantidad.setText("");
            } else if (origen == btnQuitarTodo) {
                vaciarLista();
            } else if (origen == btnRegistrarControl) {
                if (cantidadLista == 0) {
                    throw new IllegalArgumentException(
                            "Agregue al menos una talla defectuosa, o use \"Todas aprobadas\".");
                }
                // Copiar a un arreglo del tamano exacto
                PrendaDefectuosa[] defectuosas = new PrendaDefectuosa[cantidadLista];
                for (int i = 0; i < cantidadLista; i++) {
                    defectuosas[i] = lista[i];
                }
                gestion.controlCalidad(idSeleccionado(), rol, defectuosas);
                vaciarLista();
            } else if (origen == btnAprobadas) {
                gestion.controlCalidad(idSeleccionado(), rol, new PrendaDefectuosa[0]);
                vaciarLista();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese una cantidad numerica valida.",
                    "Dato incorrecto", JOptionPane.WARNING_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Operacion no permitida", JOptionPane.ERROR_MESSAGE);
        }

        cargarLista();
        cargarPorRehacer();
    }

    private String idSeleccionado() {
        Object seleccionado = cmbPedido.getSelectedItem();
        if (seleccionado == null) {
            throw new IllegalStateException("No hay pedidos registrados.");
        }
        return seleccionado.toString();
    }

    private void vaciarLista() {
        lista = new PrendaDefectuosa[20];
        cantidadLista = 0;
    }

    // ================= Actualizar pantalla =================

    private void recargarPedidos() {
        Object seleccionado = cmbPedido.getSelectedItem();
        cmbPedido.removeAllItems();
        Pedido[] pedidos = gestion.getPedidos();
        for (int i = 0; i < gestion.getTotalPedidos(); i++) {
            cmbPedido.addItem(pedidos[i].getId());
        }
        if (seleccionado != null) {
            cmbPedido.setSelectedItem(seleccionado);
        }
    }

    private void cargarLista() {
        modeloLista.setRowCount(0);
        for (int i = 0; i < cantidadLista; i++) {
            Object[] fila = { lista[i].getTalla(), lista[i].getCantidad() };
            modeloLista.addRow(fila);
        }
    }

    private void cargarPorRehacer() {
        modeloRehacer.setRowCount(0);
        Object seleccionado = cmbPedido.getSelectedItem();
        if (seleccionado == null) {
            lblEstado.setText("  No hay pedidos registrados.");
            return;
        }
        Pedido pedido = gestion.buscarPedido(seleccionado.toString());
        if (pedido == null) {
            return;
        }
        lblEstado.setText("  Pedido " + pedido.getId() + " - Estado actual: " + pedido.getEstado());
        PrendaDefectuosa[] porRehacer = pedido.getPrendasPorRehacer();
        for (int i = 0; i < porRehacer.length; i++) {
            Object[] fila = { porRehacer[i].getTalla(), porRehacer[i].getCantidad() };
            modeloRehacer.addRow(fila);
        }
    }
}