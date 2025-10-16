package com.gestor.entidades;

import java.util.ArrayList;
import java.util.List;

public class Factura {
    private String idFactura;
    private Cliente cliente;
    private List<Producto> productos;
    private double subtotal;
    private double impuestos;
    private double total;

    // 🔹 Constructor
    public Factura(String idFactura, Cliente cliente) {
        this.idFactura = idFactura;
        this.cliente = cliente;
        this.productos = new ArrayList<>();
    }

    // 🔹 Métodos principales
    public void agregarProducto(Producto p) {
        productos.add(p);
        recalcularTotales();
    }

    private void recalcularTotales() {
        subtotal = 0;
        for (Producto p : productos) {
            subtotal += p.calcularValorTotal();
        }
        impuestos = subtotal * 0.12; // IVA del 12% (puedes cambiarlo)
        total = subtotal + impuestos;
    }

    // 🔹 Serialización de productos (para guardar en archivo)
    public String getDetalleProductosSerializado() {
        StringBuilder sb = new StringBuilder();
        for (Producto p : productos) {
            sb.append(p.getCodigo()).append(",").append(p.getCantidad()).append("|");
        }
        return sb.toString();
    }

    // 🔹 Getters
    public String getIdFactura() { return idFactura; }
    public Cliente getCliente() { return cliente; }
    public List<Producto> getProductos() { return productos; }
    public double getSubtotal() { return subtotal; }
    public double getImpuestos() { return impuestos; }
    public double getTotal() { return total; }

    @Override
    public String toString() {
        return "Factura{" +
                "idFactura='" + idFactura + '\'' +
                ", cliente=" + cliente.getNombre() +
                ", subtotal=" + subtotal +
                ", impuestos=" + impuestos +
                ", total=" + total +
                '}';
    }
}
