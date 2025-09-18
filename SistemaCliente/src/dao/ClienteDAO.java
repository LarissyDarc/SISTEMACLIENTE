package dao;

import model.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
	// CREATE
    public void inserir(Cliente cliente) {
    	 String sql = "INSERT INTO clientes (nome, email, telefone, cpf) VALUES (?, ?, ?, ?)";
         try (Connection conn = Conexao.conectar();
              PreparedStatement stmt = conn.prepareStatement(sql)) {
             stmt.setString(1, cliente.getNome());
             stmt.setString(2, cliente.getEmail());
             stmt.setString(3, cliente.getTelefone());
             stmt.setString(4, cliente.getCpf());
             stmt.executeUpdate();
             System.out.println("Cliente cadastrado com sucesso!");
         } catch (SQLException e) {
             System.out.println("Erro ao cadastrar cliente: " + e.getMessage());
         }
     }

     public List<Cliente> listar() {
         List<Cliente> lista = new ArrayList<>();
         String sql = "SELECT * FROM clientes";
         try (Connection conn = Conexao.conectar();
              Statement stmt = conn.createStatement();
              ResultSet rs = stmt.executeQuery(sql)) {
             while (rs.next()) {
                 Cliente cliente = new Cliente();
                 cliente.setId(rs.getInt("id"));
                 cliente.setNome(rs.getString("nome"));
                 cliente.setEmail(rs.getString("email"));
                 cliente.setTelefone(rs.getString("telefone"));
                 cliente.setCpf(rs.getString("cpf"));
                 lista.add(cliente);
             }
         } catch (SQLException e) {
             System.out.println("Erro ao listar clientes: " + e.getMessage());
         }
         return lista;
     }

     public void atualizar(Cliente cliente) {
         String sql = "UPDATE clientes SET nome = ?, email = ?, telefone = ?, cpf = ? WHERE id = ?";
         try (Connection conn = Conexao.conectar();
              PreparedStatement stmt = conn.prepareStatement(sql)) {
             stmt.setString(1, cliente.getNome());
             stmt.setString(2, cliente.getEmail());
             stmt.setString(3, cliente.getTelefone());
             stmt.setString(4, cliente.getCpf());
             stmt.setInt(5, cliente.getId());
             stmt.executeUpdate();
             System.out.println("Cliente atualizado com sucesso!");
         } catch (SQLException e) {
             System.out.println("Erro ao atualizar cliente: " + e.getMessage());
         }
     }

     public void excluir(int id) {
         String sql = "DELETE FROM clientes WHERE id = ?";
         try (Connection conn = Conexao.conectar();
              PreparedStatement stmt = conn.prepareStatement(sql)) {
             stmt.setInt(1, id);
             stmt.executeUpdate();
             System.out.println("Cliente excluído com sucesso!");
         } catch (SQLException e) {
             System.out.println("Erro ao excluir cliente: " + e.getMessage());
         }
     }
 }