package br.com.fiap.dao;

import br.com.fiap.factory.ConnectionFactory;
import br.com.fiap.model.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

  public void insert(Usuario usuario) {
    String sql =
        "INSERT INTO USUARIO (ID_USUARIO, NOME, EMAIL, CPF_CNPJ, SENHA, DATA_CADASTRO) VALUES (?, ?, ?, ?, ?, ?)";

    try (Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

      stmt.setInt(1, usuario.getIdUsuario());
      stmt.setString(2, usuario.getNome());
      stmt.setString(3, usuario.getEmail());
      stmt.setString(4, usuario.getCpfCnpj());
      stmt.setString(5, usuario.getSenha());

      // Converte LocalDate → java.sql.Date
      if (usuario.getDataCadastro() != null) {
        stmt.setDate(6, Date.valueOf(usuario.getDataCadastro()));
      } else {
        stmt.setNull(6, Types.DATE);
      }

      stmt.executeUpdate();
      System.out.println("Usuário inserido com sucesso!");

    } catch (SQLException e) {
      System.err.println("Erro ao inserir usuário: " + e.getMessage());
    }
  }

  public List<Usuario> getAll() {
    List<Usuario> lista = new ArrayList<>();
    String sql = "SELECT * FROM USUARIO";

    try (Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery()) {

      while (rs.next()) {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(rs.getInt("ID_USUARIO"));
        usuario.setNome(rs.getString("NOME"));
        usuario.setEmail(rs.getString("EMAIL"));
        usuario.setCpfCnpj(rs.getString("CPF_CNPJ"));
        usuario.setSenha(rs.getString("SENHA"));

        Date data = rs.getDate("DATA_CADASTRO");
        if (data != null) {
          usuario.setDataCadastro(data.toLocalDate());
        }

        lista.add(usuario);
      }

    } catch (SQLException e) {
      System.err.println("Erro ao consultar usuários: " + e.getMessage());
    }

    return lista;
  }

  public void delete(int idUsuario) {
    String sql = "DELETE FROM USUARIO WHERE ID_USUARIO = ?";

    try (Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

      stmt.setInt(1, idUsuario);
      int linhas = stmt.executeUpdate();

      if (linhas > 0) {
        System.out.println("Usuário removido com sucesso!");
      } else {
        System.out.println("Nenhum usuário encontrado com o ID informado.");
      }

    } catch (SQLException e) {
      System.err.println("Erro ao remover usuário: " + e.getMessage());
    }
  }

  public void update(Usuario usuario) {
    String sql =
        "UPDATE USUARIO SET NOME = ?, EMAIL = ?, CPF_CNPJ = ?, SENHA = ?, DATA_CADASTRO = ? WHERE ID_USUARIO = ?";

    try (Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

      stmt.setString(1, usuario.getNome());
      stmt.setString(2, usuario.getEmail());
      stmt.setString(3, usuario.getCpfCnpj());
      stmt.setString(4, usuario.getSenha());
      if (usuario.getDataCadastro() != null) {
        stmt.setDate(5, Date.valueOf(usuario.getDataCadastro()));
      } else {
        stmt.setNull(5, Types.DATE);
      }
      stmt.setInt(6, usuario.getIdUsuario());

      stmt.executeUpdate();
      System.out.println("Usuário atualizado com sucesso!");

    } catch (SQLException e) {
      System.err.println("Erro ao atualizar usuário: " + e.getMessage());
    }
  }

  public Usuario getById(int idUsuario) {
    Usuario usuario = null;
    String sql = "SELECT * FROM USUARIO WHERE ID_USUARIO = ?";

    try (Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

      stmt.setInt(1, idUsuario);

      try (ResultSet rs = stmt.executeQuery()) {
        if (rs.next()) {
          usuario = new Usuario();
          usuario.setIdUsuario(rs.getInt("ID_USUARIO"));
          usuario.setNome(rs.getString("NOME"));
          usuario.setEmail(rs.getString("EMAIL"));
          usuario.setCpfCnpj(rs.getString("CPF_CNPJ"));
          usuario.setSenha(rs.getString("SENHA"));

          Date data = rs.getDate("DATA_CADASTRO");
          if (data != null) {
            usuario.setDataCadastro(data.toLocalDate());
          }
        }
      }

    } catch (SQLException e) {
      System.err.println("Erro ao buscar usuário: " + e.getMessage());
    }

    return usuario;
  }
}
