/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinalPOO_202602;

public class Pedido {
    private String id;
    private String cliente;
    private double total;
    private boolean requiereAcabado; // estampado o bordado
    private Insumo[] insumos;        // tela e insumos a descontar

    private Estado estado;
    private double adelanto;
    private boolean adelantoRetenido;
    private boolean adelantoDevuelto;
    private PrendaDefectuosa[] prendasPorRehacer;
    private CambioEstado[] historial;
    private int totalCambios; // cuantos cambios hay guardados en el historial

    public Pedido(String id, String cliente, double total,
                  boolean requiereAcabado, Insumo[] insumos) {
        this.id = id;
        this.cliente = cliente;
        this.total = total;
        this.requiereAcabado = requiereAcabado;
        this.insumos = insumos;
        this.estado = Estado.PENDIENTE;
        this.adelanto = 0;
        this.adelantoRetenido = false;
        this.adelantoDevuelto = false;
        this.prendasPorRehacer = new PrendaDefectuosa[0];
        this.historial = new CambioEstado[50]; // capacidad maxima
        this.totalCambios = 0;
    }

    // ================= Getters y Setters =================

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public boolean isRequiereAcabado() {
        return requiereAcabado;
    }

    public void setRequiereAcabado(boolean requiereAcabado) {
        this.requiereAcabado = requiereAcabado;
    }

    public Insumo[] getInsumos() {
        return insumos;
    }

    public void setInsumos(Insumo[] insumos) {
        this.insumos = insumos;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public double getAdelanto() {
        return adelanto;
    }

    public void setAdelanto(double adelanto) {
        this.adelanto = adelanto;
    }

    public boolean isAdelantoRetenido() {
        return adelantoRetenido;
    }

    public void setAdelantoRetenido(boolean adelantoRetenido) {
        this.adelantoRetenido = adelantoRetenido;
    }

    public boolean isAdelantoDevuelto() {
        return adelantoDevuelto;
    }

    public void setAdelantoDevuelto(boolean adelantoDevuelto) {
        this.adelantoDevuelto = adelantoDevuelto;
    }

    public PrendaDefectuosa[] getPrendasPorRehacer() {
        return prendasPorRehacer;
    }

    public void setPrendasPorRehacer(PrendaDefectuosa[] prendasPorRehacer) {
        this.prendasPorRehacer = prendasPorRehacer;
    }

    public CambioEstado[] getHistorial() {
        return historial;
    }

    public void setHistorial(CambioEstado[] historial) {
        this.historial = historial;
    }

    public int getTotalCambios() {
        return totalCambios;
    }

    public void setTotalCambios(int totalCambios) {
        this.totalCambios = totalCambios;
    }

    // ================= Validaciones =================

    private void validarRol(Rol actual, Rol requerido) {
        if (actual != requerido) {
            throw new SecurityException("Accion permitida solo para: " + requerido);
        }
    }

    private void validarEstado(Estado[] permitidos) {
        if (estado.esFinal()) {
            throw new IllegalStateException(
                    "El pedido esta " + estado + " y no puede modificarse.");
        }
        boolean valido = false;
        for (int i = 0; i < permitidos.length; i++) {
            if (permitidos[i] == estado) {
                valido = true;
            }
        }
        if (!valido) {
            throw new IllegalStateException("Operacion no valida desde el estado " + estado);
        }
    }

    private void cambiarEstado(Estado nuevo, Rol rol, String detalle) {
        if (totalCambios >= historial.length) {
            throw new IllegalStateException("El historial esta lleno.");
        }
        historial[totalCambios] = new CambioEstado(estado, nuevo, rol, detalle);
        totalCambios++;
        estado = nuevo;
    }

    private String textoPrendas(PrendaDefectuosa[] prendas) {
        String texto = "";
        for (int i = 0; i < prendas.length; i++) {
            texto = texto + prendas[i];
            if (i < prendas.length - 1) {
                texto = texto + ", ";
            }
        }
        return texto;
    }

    // ================= 1. Confirmacion (Ejecutivo) =================

    public void confirmar(Rol rol, double montoAdelanto) {
        validarRol(rol, Rol.EJECUTIVO);
        validarEstado(new Estado[] { Estado.PENDIENTE });
        if (montoAdelanto < total * 0.50) {
            throw new IllegalArgumentException(
                    "El adelanto debe ser al menos el 50% del total (" + (total * 0.50) + ")");
        }
        this.adelanto = montoAdelanto;
        cambiarEstado(Estado.CONFIRMADO, rol, "Adelanto registrado: " + montoAdelanto);
    }

    // ================= 2. Corte (Jefe de Produccion) =================

    public void iniciarCorte(Rol rol, Inventario inventario) {
        validarRol(rol, Rol.JEFE_PRODUCCION);
        validarEstado(new Estado[] { Estado.CONFIRMADO });
        inventario.descontar(insumos);
        cambiarEstado(Estado.EN_CORTE, rol, "Inicio de corte; insumos descontados del inventario");
    }

    // ================= 3. Confeccion y acabado =================

    public void registrarConfeccion(Rol rol) {
        validarRol(rol, Rol.JEFE_PRODUCCION);
        validarEstado(new Estado[] { Estado.EN_CORTE });
        cambiarEstado(Estado.EN_CONFECCION, rol, "Inicio de confeccion");
    }

    public void registrarAcabado(Rol rol) {
        validarRol(rol, Rol.JEFE_PRODUCCION);
        validarEstado(new Estado[] { Estado.EN_CONFECCION });
        if (!requiereAcabado) {
            throw new IllegalStateException("El pedido no incluye estampado ni bordado.");
        }
        cambiarEstado(Estado.EN_ACABADO, rol, "Inicio de estampado/bordado");
    }

    // ================= 4. Control de calidad =================

    // Recibe el arreglo de prendas defectuosas por talla (longitud 0 si todas se aprobaron)
    public void registrarControlCalidad(Rol rol, PrendaDefectuosa[] defectuosas) {
        validarRol(rol, Rol.JEFE_PRODUCCION);
        if (requiereAcabado) {
            validarEstado(new Estado[] { Estado.EN_ACABADO });
        } else {
            validarEstado(new Estado[] { Estado.EN_CONFECCION });
        }

        // Contar cuantas tallas tienen defectuosas
        int cuantas = 0;
        for (int i = 0; i < defectuosas.length; i++) {
            if (defectuosas[i].getCantidad() > 0) {
                cuantas++;
            }
        }

        // Crear arreglo con tamano exacto y llenarlo
        prendasPorRehacer = new PrendaDefectuosa[cuantas];
        int posicion = 0;
        for (int i = 0; i < defectuosas.length; i++) {
            if (defectuosas[i].getCantidad() > 0) {
                prendasPorRehacer[posicion] = defectuosas[i];
                posicion++;
            }
        }

        if (cuantas == 0) {
            cambiarEstado(Estado.LISTO_PARA_DESPACHO, rol, "Todas las prendas aprobadas");
        } else {
            // Las defectuosas vuelven a confeccionarse
            cambiarEstado(Estado.EN_CONFECCION, rol,
                    "Prendas defectuosas por talla: " + textoPrendas(prendasPorRehacer));
        }
    }

    // ================= 5. Despacho o cancelacion =================

    public void entregar(Rol rol) {
        validarRol(rol, Rol.JEFE_PRODUCCION);
        validarEstado(new Estado[] { Estado.LISTO_PARA_DESPACHO });
        cambiarEstado(Estado.ENTREGADO, rol, "Pedido entregado al cliente");
    }

    public void cancelar(Rol rol) {
        validarEstado(new Estado[] { Estado.PENDIENTE, Estado.CONFIRMADO, Estado.EN_CORTE,
                Estado.EN_CONFECCION, Estado.EN_ACABADO, Estado.LISTO_PARA_DESPACHO });

        if (estado == Estado.PENDIENTE || estado == Estado.CONFIRMADO) {
            adelantoDevuelto = true;
            cambiarEstado(Estado.CANCELADO, rol,
                    "Cancelado antes del corte: adelanto devuelto (" + adelanto + ")");
        } else {
            adelantoRetenido = true;
            cambiarEstado(Estado.CANCELADO, rol,
                    "Cancelado despues del corte: adelanto retenido (" + adelanto + ")");
        }
    }
}