package controller;

import dao.ClienteDAO;
import model.Cliente;
import java.util.List;

public class ClienteController {
    private ClienteDAO dao;

    public ClienteController() {
        dao = new ClienteDAO();
    }

    public void cadastrarCliente(Cliente cliente) {
        if (cliente.getNome().isEmpty() || cliente.getEmail().isEmpty() ||
            cliente.getTelefone().isEmpty() || cliente.getCpf().isEmpty()) {
            System.out.println("Todos os campos são obrigatórios.");
            return;
        }
        if (!cliente.getEmail().contains("@")) {
            System.out.println("Email inválido.");
            return;
        }
        if (cliente.getCpf().length() != 11) {
            System.out.println("CPF deve conter 11 dígitos.");
            return;
        }
        dao.inserir(cliente);
    }

    public void listarClientes() {
        List<Cliente> clientes = dao.listar();
        for (Cliente c : clientes) {
            System.out.println("ID: " + c.getId() + " | Nome: " + c.getNome() +
                               " | Email: " + c.getEmail() + " | Telefone: " + c.getTelefone() +
                               " | CPF: " + c.getCpf());
        }
    }

    public void atualizarCliente(Cliente cliente) {
        dao.atualizar(cliente);
    }

    public void excluirCliente(int id) {
        dao.excluir(id);
    }
}