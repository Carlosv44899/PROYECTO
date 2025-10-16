package com.gestor.entidades.cliente;

import com.gestor.entidades.Cliente;  // IMPORT CORRECTO
import com.gestor.repositorio.Repositorio;
import java.util.ArrayList;
import java.util.List;

public class GestorClientes {

    private final Repositorio repositorio = new Repositorio();
    private final List<Cliente> clientes;

    public GestorClientes() {
        clientes = repositorio.cargarClientes();
    }

    public void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
        repositorio.guardarClientes(clientes);
    }

    public List<Cliente> listarClientes() {
        return new ArrayList<>(clientes);
    }

    public Cliente buscarPorId(String id) {
        for (Cliente c : clientes) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    public boolean modificarCliente(String id, String nuevoNombre, String nuevaDireccion, String nuevoTelefono) {
        Cliente c = buscarPorId(id);
        if (c != null) {
            c.setNombre(nuevoNombre);
            c.setDireccion(nuevaDireccion);
            c.setTelefono(nuevoTelefono);
            repositorio.guardarClientes(clientes);
            return true;
        }
        return false;
    }

    public boolean eliminarCliente(String id) {
        Cliente c = buscarPorId(id);
        if (c != null) {
            clientes.remove(c);
            repositorio.guardarClientes(clientes);
            return true;
        }
        return false;
    }
}
