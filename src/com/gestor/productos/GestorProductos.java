package com.gestor.productos;

import com.gestor.entidades.Producto;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestorProductos {

    private static final String ARCHIVO = "productos.txt";
    private static final String SEP = ";";
    private final List<Producto> productos;

    public GestorProductos() {
        productos = cargar();
    }

    public List<Producto> cargar() {
        List<Producto> lista = new ArrayList<>();
        File file = new File(ARCHIVO);
        if (!file.exists()) return lista;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] campos = linea.split(SEP);
                if (campos.length == 4) {
                    lista.add(new Producto(
                        campos[0],
                        campos[1],
                        Double.parseDouble(campos[2]),
                        Integer.parseInt(campos[3])
                    ));
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer productos: " + e.getMessage());
        }
        return lista;
    }

    public void guardar() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO))) {
            for (Producto p : productos) {
                bw.write(p.getCodigo() + SEP + p.getNombre() + SEP + p.getPrecio() + SEP + p.getCantidad());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al guardar productos: " + e.getMessage());
        }
    }

    // --- CRUD ---
    public void agregarProducto(Producto producto) {
        productos.add(producto);
        guardar();
    }

    public List<Producto> listarProductos() {
        return new ArrayList<>(productos);
    }

    public Producto buscarPorCodigo(String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) return p;
        }
        return null;
    }

    public void modificarProducto(String codigo, String nuevoNombre, double nuevoPrecio, int nuevaCantidad) {
        Producto p = buscarPorCodigo(codigo);
        if (p != null) {
            p.setNombre(nuevoNombre);
            p.setPrecio(nuevoPrecio);
            p.setCantidad(nuevaCantidad);
            guardar();
        }
    }

    public boolean eliminarProducto(String codigo) {
        Producto p = buscarPorCodigo(codigo);
        if (p != null) {
            productos.remove(p);
            guardar();
            return true;
        }
        return false;
    }
}
