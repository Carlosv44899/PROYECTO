package com.gestor.main;

import com.gestor.entidades.Cliente;
import com.gestor.entidades.Producto;
import com.gestor.entidades.cliente.GestorClientes;
import com.gestor.facturacion.GestorFacturacion;
import com.gestor.productos.GestorProductos;
import java.awt.HeadlessException;

import javax.swing.*;
import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        GestorClientes gestorClientes = new GestorClientes();
        GestorProductos gestorProductos = new GestorProductos();
        GestorFacturacion gestorFacturacion = new GestorFacturacion();

        int opcion;

        do {
            String menu = """
                    --- SISTEMA SUPERMERCADO ---
                    
                    [1] Mantenimiento de productos
                    [2] Mantenimiento de clientes
                    [3] Facturación
                    [4] Salir
                    
                    Seleccione una opción:
                    """;

            opcion = leerEntero(menu);

            switch (opcion) {
                case 1 -> menuProductos(gestorProductos);
                case 2 -> menuClientes(gestorClientes);
                case 3 -> menuFacturacion(gestorFacturacion, gestorClientes, gestorProductos);
                case 4 -> JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
                default -> JOptionPane.showMessageDialog(null, "Opción inválida.");
            }

        } while (opcion != 4);
    }

    // -------------------------------
    //   MÓDULO PRODUCTOS
    // -------------------------------
    private static void menuProductos(GestorProductos gestor) {
        int opcion;
        do {
            String menu = """
                    --- MANTENIMIENTO DE PRODUCTOS ---
                    
                    [1] Agregar producto
                    [2] Listar productos
                    [3] Buscar producto por código
                    [4] Modificar producto
                    [5] Eliminar producto
                    [6] Volver al menú principal
                    """;

            opcion = leerEntero(menu);

            switch (opcion) {
                case 1 -> {
                    String codigo = JOptionPane.showInputDialog("Código:");
                    String nombre = JOptionPane.showInputDialog("Nombre:");
                    double precio = Double.parseDouble(JOptionPane.showInputDialog("Precio:"));
                    int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cantidad:"));
                    gestor.agregarProducto(new Producto(codigo, nombre, precio, cantidad));
                }
                case 2 -> {
                    List<Producto> lista = gestor.listarProductos();
                    StringBuilder sb = new StringBuilder("--- PRODUCTOS ---\n");
                    for (Producto p : lista) sb.append(p).append("\n");
                    JOptionPane.showMessageDialog(null, sb.toString());
                }
                case 3 -> {
                    String codigo = JOptionPane.showInputDialog("Ingrese el código:");
                    Producto p = gestor.buscarPorCodigo(codigo);
                    JOptionPane.showMessageDialog(null, p != null ? p.toString() : "No encontrado.");
                }
                case 4 -> {
                    String codigo = JOptionPane.showInputDialog("Código del producto a modificar:");
                    Producto p = gestor.buscarPorCodigo(codigo);
                    if (p != null) {
                        String nuevoNombre = JOptionPane.showInputDialog("Nuevo nombre:", p.getNombre());
                        double nuevoPrecio = Double.parseDouble(JOptionPane.showInputDialog("Nuevo precio:", p.getPrecio()));
                        int nuevaCantidad = Integer.parseInt(JOptionPane.showInputDialog("Nueva cantidad:", p.getCantidad()));
                        gestor.modificarProducto(codigo, nuevoNombre, nuevoPrecio, nuevaCantidad);
                    } else {
                        JOptionPane.showMessageDialog(null, "Producto no encontrado.");
                    }
                }
                case 5 -> {
                    String codigo = JOptionPane.showInputDialog("Código del producto a eliminar:");
                    if (gestor.eliminarProducto(codigo)) {
                        JOptionPane.showMessageDialog(null, "Producto eliminado.");
                    } else {
                        JOptionPane.showMessageDialog(null, "No se encontró el producto.");
                    }
                }
            }

        } while (opcion != 6);
    }

    // -------------------------------
    //   MÓDULO CLIENTES
    // -------------------------------
    private static void menuClientes(GestorClientes gestor) {
        int opcion;
        do {
            String menu = """
                    --- MANTENIMIENTO DE CLIENTES ---
                    
                    [1] Agregar cliente
                    [2] Listar clientes
                    [3] Buscar cliente por ID
                    [4] Modificar cliente
                    [5] Eliminar cliente
                    [6] Volver al menú principal
                    """;

            opcion = leerEntero(menu);

            switch (opcion) {
                case 1 -> {
                    String id = JOptionPane.showInputDialog("ID:");
                    String nombre = JOptionPane.showInputDialog("Nombre:");
                    String direccion = JOptionPane.showInputDialog("Dirección:");
                    String telefono = JOptionPane.showInputDialog("Teléfono:");
                    gestor.agregarCliente(new Cliente(id, nombre, direccion, telefono));
                }
                case 2 -> {
                    List<Cliente> lista = gestor.listarClientes();
                    StringBuilder sb = new StringBuilder("--- CLIENTES ---\n");
                    for (Cliente c : lista) sb.append(c).append("\n");
                    JOptionPane.showMessageDialog(null, sb.toString());
                }
                case 3 -> {
                    String id = JOptionPane.showInputDialog("Ingrese el ID del cliente:");
                    Cliente c = gestor.buscarPorId(id);
                    JOptionPane.showMessageDialog(null, c != null ? c.toString() : "No encontrado.");
                }
                case 4 -> {
                    String id = JOptionPane.showInputDialog("ID del cliente a modificar:");
                    Cliente c = gestor.buscarPorId(id);
                    if (c != null) {
                        String nuevoNombre = JOptionPane.showInputDialog("Nuevo nombre:", c.getNombre());
                        String nuevaDireccion = JOptionPane.showInputDialog("Nueva dirección:", c.getDireccion());
                        String nuevoTelefono = JOptionPane.showInputDialog("Nuevo teléfono:", c.getTelefono());
                        gestor.modificarCliente(id, nuevoNombre, nuevaDireccion, nuevoTelefono);
                    } else {
                        JOptionPane.showMessageDialog(null, "Cliente no encontrado.");
                    }
                }
                case 5 -> {
                    String id = JOptionPane.showInputDialog("ID del cliente a eliminar:");
                    if (gestor.eliminarCliente(id)) {
                        JOptionPane.showMessageDialog(null, "Cliente eliminado.");
                    } else {
                        JOptionPane.showMessageDialog(null, "No se encontró el cliente.");
                    }
                }
            }

        } while (opcion != 6);
    }

    // -------------------------------
    //   MÓDULO FACTURACIÓN
    // -------------------------------
    private static void menuFacturacion(GestorFacturacion gestorFacturacion, GestorClientes gestorClientes, GestorProductos gestorProductos) {
        gestorFacturacion.generarFactura(gestorClientes, gestorProductos);
    }

    // -------------------------------
    //   MÉTODO AUXILIAR
    // -------------------------------
    private static int leerEntero(String mensaje) {
        try {
            return Integer.parseInt(JOptionPane.showInputDialog(mensaje));
        } catch (HeadlessException | NumberFormatException e) {
            return -1;
        }
    }
}
