package com.gestor.repositorio;

import com.gestor.entidades.Cliente;
import com.gestor.entidades.Producto;
import java.util.ArrayList;
import java.util.List;

public class Repositorio {
    private final ArchivoManager archivoManager = new ArchivoManager();
    private static final String ARCH_PRODUCTOS = "productos.txt";
    private static final String ARCH_CLIENTES = "clientes.txt";
    private static final String SEP = ";";

    // --- CLIENTES ---
    public List<Cliente> cargarClientes() {
        List<String> lineas = archivoManager.leerArchivo(ARCH_CLIENTES);
        List<Cliente> clientes = new ArrayList<>();

        for (String linea : lineas) {
            String[] datos = linea.split(SEP);
            if (datos.length == 4) {
                clientes.add(new Cliente(
                    datos[0],  // id
                    datos[1],  // nombre
                    datos[2],  // direccion
                    datos[3]   // telefono
                ));
            }
        }
        return clientes;
    }

    public void guardarClientes(List<Cliente> clientes) {
        List<String> lineas = new ArrayList<>();
        for (Cliente c : clientes) {
            lineas.add(c.getId() + SEP + c.getNombre() + SEP + c.getDireccion() + SEP + c.getTelefono());
        }
        archivoManager.escribirArchivo(ARCH_CLIENTES, lineas);
    }

    // --- PRODUCTOS ---
    public List<Producto> cargarProductos() {
        List<String> lineas = archivoManager.leerArchivo(ARCH_PRODUCTOS);
        List<Producto> productos = new ArrayList<>();

        for (String linea : lineas) {
            String[] datos = linea.split(SEP);
            if (datos.length == 4) {
                productos.add(new Producto(
                    datos[0],                      // codigo
                    datos[1],                      // nombre
                    Double.parseDouble(datos[2]),  // precio
                    Integer.parseInt(datos[3])     // cantidad
                ));
            }
        }
        return productos;
    }

    public void guardarProductos(List<Producto> productos) {
        List<String> lineas = new ArrayList<>();
        for (Producto p : productos) {
            lineas.add(p.getCodigo() + SEP + p.getNombre() + SEP + p.getPrecio() + SEP + p.getCantidad());
        }
        archivoManager.escribirArchivo(ARCH_PRODUCTOS, lineas);
    }

public Cliente cargarCliente(String id) {
    List<Cliente> clientes = cargarClientes(); // llama al método que devuelve todos los clientes
    for (Cliente c : clientes) {
        if (c.getId().equalsIgnoreCase(id)) {
            return c;
        }
    }
    return null; // si no existe
}
}
