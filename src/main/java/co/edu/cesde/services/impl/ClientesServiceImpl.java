package co.edu.cesde.services.impl;

import co.edu.cesde.models.Cliente;
import co.edu.cesde.services.IClientesService;

import java.util.List;

public class ClientesServiceImpl implements IClientesService {

    private final AlmacenVentas almacenVentas;


    public ClientesServiceImpl(AlmacenVentas almacenVentas) {
        this.almacenVentas = almacenVentas;
    }

    @Override
    public void registrarCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo.");
        }

        for (Cliente clienteExistente : almacenVentas.getClientes()) {
            if (clienteExistente.getNombreCliente().equalsIgnoreCase(cliente.getNombreCliente())) {
                throw new IllegalArgumentException("Ya existe un cliente con ese nombre.");
            }
        }

        almacenVentas.getClientes().add(cliente);
    }

    @Override
    public List<Cliente> listarClientes() {
        return almacenVentas.getClientes();
    }

    @Override
    public Cliente getCliente(int idCliente) {
        for (Cliente cliente : almacenVentas.getClientes()) {
            if (cliente.getIdCliente() == idCliente) {
                return cliente;
            }
        }
        return null;
    }
}

