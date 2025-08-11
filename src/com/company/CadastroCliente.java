package com.company;

import java.util.ArrayList;
import java.util.List;

public class CadastroCliente {

    private final List<Cliente> clientes = new ArrayList<>();

    public List<Cliente> getClientes(){
        return clientes;
    }

    public void adicionar (Cliente cliente){
        clientes.add(cliente);
    }

    public List<Cliente> consultar(List<Cliente> filtro){
        List<Cliente> clientesFiltrados = new ArrayList<>();

        return null;
    }
}
