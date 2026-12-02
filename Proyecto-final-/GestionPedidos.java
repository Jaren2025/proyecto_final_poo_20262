/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinalPOO_202602;

public class GestionPedidos {
    private Pedido[] pedidos;
    private int totalPedidos;
    private Inventario inventario;

    public GestionPedidos() {
        this.pedidos = new Pedido[100]; // capacidad maxima
        this.totalPedidos = 0;
        this.inventario = new Inventario();

        // Datos iniciales de ejemplo
        inventario.registrar(new Insumo("T-001", "Tela algodon (m)", 100, 12.50));
        inventario.registrar(new Insumo("H-001", "Hilo (conos)", 20, 3.00));
    }

    public Pedido[] getPedidos() {
        return pedidos;
    }

    public void setPedidos(Pedido[] pedidos) {
        this.pedidos = pedidos;
    }

    public int getTotalPedidos() {
        return totalPedidos;
    }

    public void setTotalPedidos(int totalPedidos) {
        this.totalPedidos = totalPedidos;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public void setInventario(Inventario inventario) {
        this.inventario = inventario;
    }

    // ================= Registro y busqueda =================

    public void registrarPedido(Pedido nuevo) {
        if (buscarPedido(nuevo.getId()) != null) {
            throw new IllegalArgumentException("Ya existe el pedido " + nuevo.getId());
        }
        if (totalPedidos >= pedidos.length) {
            throw new IllegalStateException("No se pueden registrar mas pedidos.");
        }
        pedidos[totalPedidos] = nuevo;
        totalPedidos++;
    }

    public Pedido buscarPedido(String id) {
        for (int i = 0; i < totalPedidos; i++) {
            if (pedidos[i].getId().equals(id)) {
                return pedidos[i];
            }
        }
        return null;
    }

    private Pedido obtener(String id) {
        Pedido pedido = buscarPedido(id);
        if (pedido == null) {
            throw new IllegalArgumentException("No existe el pedido " + id);
        }
        return pedido;
    }

    // ================= Operaciones sobre un pedido (por ID) =================

    public void confirmarPedido(String id, Rol rol, double adelanto) {
        obtener(id).confirmar(rol, adelanto);
    }

    public void iniciarCorte(String id, Rol rol) {
        obtener(id).iniciarCorte(rol, inventario);
    }

    public void registrarConfeccion(String id, Rol rol) {
        obtener(id).registrarConfeccion(rol);
    }

    public void registrarAcabado(String id, Rol rol) {
        obtener(id).registrarAcabado(rol);
    }

    public void controlCalidad(String id, Rol rol, PrendaDefectuosa[] defectuosas) {
        obtener(id).registrarControlCalidad(rol, defectuosas);
    }

    public void entregarPedido(String id, Rol rol) {
        obtener(id).entregar(rol);
    }

    public void cancelarPedido(String id, Rol rol) {
        obtener(id).cancelar(rol);
    }
}