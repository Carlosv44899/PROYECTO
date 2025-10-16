package com.gestor.facturacion;

import com.gestor.entidades.Cliente;
import com.gestor.entidades.Factura;
import com.gestor.entidades.cliente.GestorClientes;
import com.gestor.productos.GestorProductos;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestorFacturacion {
    private static final String ARCHIVO = "facturas.txt";
    private static final String SEP = ";";

    public void guardar(List<Factura> facturas) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO))) {
            for (Factura f : facturas) {
                bw.write(f.getIdFactura() + SEP
                        + f.getCliente().getId() + SEP
                        + f.getDetalleProductosSerializado() + SEP
                        + f.getSubtotal() + SEP
                        + f.getImpuestos() + SEP
                        + f.getTotal());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al guardar facturas: " + e.getMessage());
        }
    }

    public List<Factura> cargar(List<Cliente> clientes) {
        List<Factura> facturas = new ArrayList<>();
        File file = new File(ARCHIVO);
        if (!file.exists()) return facturas;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] campos = linea.split(SEP);
                if (campos.length == 6) {
                    String idFactura = campos[0];
                    String idCliente = campos[1];
                    Cliente cliente = clientes.stream()
                            .filter(c -> c.getId().equals(idCliente))
                            .findFirst().orElse(null);

                    if (cliente != null) {
                        Factura f = new Factura(idFactura, cliente);
                        facturas.add(f);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer facturas: " + e.getMessage());
        }
        return facturas;
    }

    public void generarFactura(GestorClientes gestorClientes, GestorProductos gestorProductos) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
