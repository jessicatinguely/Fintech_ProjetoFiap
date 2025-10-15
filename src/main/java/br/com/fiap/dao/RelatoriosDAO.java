package br.com.fiap.dao;

import br.com.fiap.factory.ConnectionFactory;
import br.com.fiap.model.Relatorios;
import java.sql.*;
import java.util.*;

public class RelatoriosDAO {

  public void insert(Relatorios r) {
    String sql =
        "INSERT INTO Relatorios (ID_Relatorio, ID_Usuario, Data_Geracao, Tipo_Relatorio) VALUES (?, ?, ?, ?)";

    try (Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

      stmt.setInt(1, r.getIdRelatorio());
      stmt.setInt(2, r.getIdUsuario());
      stmt.setDate(3, new java.sql.Date(r.getDataGeracao().getTime()));
      stmt.setString(4, r.getTipoRelatorio());

      stmt.executeUpdate();
      System.out.println("Relatório inserido com sucesso!");
    } catch (SQLException e) {
      System.err.println("Erro ao inserir relatório: " + e.getMessage());
    }
  }

  public List<Relatorios> getAll() {
    List<Relatorios> lista = new ArrayList<>();
    String sql = "SELECT * FROM Relatorios";

    try (Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery()) {

      while (rs.next()) {
        Relatorios r = new Relatorios();
        r.setIdRelatorio(rs.getInt("ID_Relatorio"));
        r.setIdUsuario(rs.getInt("ID_Usuario"));
        r.setDataGeracao(rs.getDate("Data_Geracao"));
        r.setTipoRelatorio(rs.getString("Tipo_Relatorio"));
        lista.add(r);
      }
    } catch (SQLException e) {
      System.err.println("Erro ao consultar relatórios: " + e.getMessage());
    }
    return lista;
  }
}
