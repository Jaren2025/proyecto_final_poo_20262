/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinalPOO_202602;

public class Inventario {
    private Insumo[] stock;
    private int cantidadInsumos; // cuantos insumos hay realmente guardados

    public Inventario() {
        this.stock = new Insumo[50]; // capacidad maxima
        this.cantidadInsumos = 0;
    }

    public Insumo[] getStock() {
        return stock;
    }

    public void setStock(Insumo[] stock) {
        this.stock = stock;
    }

    public int getCantidadInsumos() {
        return cantidadInsumos;
    }

    public void setCantidadInsumos(int cantidadInsumos) {
        this.cantidadInsumos = cantidadInsumos;
    }

    private Insumo buscar(String nombre) {
        for (int i = 0; i < cantidadInsumos; i++) {
            if (stock[i].getNombre().equals(nombre)) {
                return stock[i];
            }
        }
        return null;
    }

    public void agregar(String nombre, int cantidad) {
        Insumo existente = buscar(nombre);
        if (existente == null) {
            if (cantidadInsumos >= stock.length) {
                throw new IllegalStateException("El inventario esta lleno.");
            }
            stock[cantidadInsumos] = new Insumo(nombre, cantidad);
            cantidadInsumos++;
        } else {
            existente.setCantidad(existente.getCantidad() + cantidad);
        }
    }

    public int consultar(String nombre) {
        Insumo insumo = buscar(nombre);
        if (insumo == null) {
            return 0;
        }
        return insumo.getCantidad();
    }

    // Descuenta todos los insumos o ninguno
    public void descontar(Insumo[] requeridos) {
        // 1. Verificar que alcance el stock
        for (int i = 0; i < requeridos.length; i++) {
            if (consultar(requeridos[i].getNombre()) < requeridos[i].getCantidad()) {
                throw new IllegalStateException(
                        "Stock insuficiente de: " + requeridos[i].getNombre());
            }
        }
        // 2. Descontar
        for (int i = 0; i < requeridos.length; i++) {
            Insumo enStock = buscar(requeridos[i].getNombre());
            enStock.setCantidad(enStock.getCantidad() - requeridos[i].getCantidad());
        }
    }
}
