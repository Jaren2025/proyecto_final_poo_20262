/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinalPOO_202602;

public class Main {
    public static void main(String[] args) {
        // Inventario
        Inventario inventario = new Inventario();
        inventario.agregar("Tela algodon (m)", 100);
        inventario.agregar("Hilo (conos)", 20);

        // Insumos que necesita el pedido (arreglo de 2 posiciones)
        Insumo[] insumosPedido = new Insumo[2];
        insumosPedido[0] = new Insumo("Tela algodon (m)", 40);
        insumosPedido[1] = new Insumo("Hilo (conos)", 5);

        Pedido pedido = new Pedido("P-001", "Cliente SAC", 2000.0, true, insumosPedido);

        pedido.confirmar(Rol.EJECUTIVO, 1000.0);
        pedido.iniciarCorte(Rol.JEFE_PRODUCCION, inventario);
        pedido.registrarConfeccion(Rol.JEFE_PRODUCCION);
        pedido.registrarAcabado(Rol.JEFE_PRODUCCION);

        // Primer control de calidad: 2 prendas talla M defectuosas
        PrendaDefectuosa[] defectuosas = new PrendaDefectuosa[2];
        defectuosas[0] = new PrendaDefectuosa("M", 2);
        defectuosas[1] = new PrendaDefectuosa("L", 0);
        pedido.registrarControlCalidad(Rol.JEFE_PRODUCCION, defectuosas);

        // Vuelven a confeccion -> acabado
        pedido.registrarAcabado(Rol.JEFE_PRODUCCION);

        // Segundo control: todo aprobado (arreglo vacio)
        pedido.registrarControlCalidad(Rol.JEFE_PRODUCCION, new PrendaDefectuosa[0]);
        pedido.entregar(Rol.JEFE_PRODUCCION);

        System.out.println("Estado final: " + pedido.getEstado());
        System.out.println("Stock de tela: " + inventario.consultar("Tela algodon (m)"));
        System.out.println("--- Historial ---");
        for (int i = 0; i < pedido.getTotalCambios(); i++) {
            System.out.println(pedido.getHistorial()[i]);
        }

        // Un pedido ENTREGADO no puede modificarse
        try {
            pedido.cancelar(Rol.EJECUTIVO);
        } catch (IllegalStateException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
    }
}