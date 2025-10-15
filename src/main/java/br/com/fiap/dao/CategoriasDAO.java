package br.com.fiap.dao;

import br.com.fiap.factory.ConnectionFactory;
import br.com.fiap.model.Categorias;
import java.sql.*;
import java.util.*;

public class CategoriasDAO {

  public void insert(Categorias categoria) {
    String sql =
        "INSERT INTO Categorias (ID_Categoria, Nome_Categoria, Tipo_Despesa, Dividir_Despesa) VALUES (?, ?, ?, ?)";

    try (Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

      stmt.setInt(1, categoria.getIdCategoria());
      stmt.setString(2, categoria.getNomeCategoria());
      stmt.setString(3, categoria.getTipoDespesa());
      stmt.setString(4, categoria.getDividirDespesa());

      stmt.executeUpdate();
      System.out.println("Categoria inserida com sucesso!");
    } catch (SQLException e) {
      System.err.println("Erro ao inserir categoria: " + e.getMessage());
    }
  }

  public List<Categorias> getAll() {
    List<Categorias> lista = new ArrayList<>();
    String sql = "SELECT * FROM Categorias";

    try (Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery()) {

      while (rs.next()) {
        Categorias c = new Categorias();
        c.setIdCategoria(rs.getInt("ID_Categoria"));
        c.setNomeCategoria(rs.getString("Nome_Categoria"));
        c.setTipoDespesa(rs.getString("Tipo_Despesa"));
        c.setDividirDespesa(rs.getString("Dividir_Despesa"));
        lista.add(c);
      }
    } catch (SQLException e) {
      System.err.println("Erro ao consultar categorias: " + e.getMessage());
    }
    return lista;
  }
}
