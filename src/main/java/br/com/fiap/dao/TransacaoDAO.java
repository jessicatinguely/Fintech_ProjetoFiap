package br.com.fiap.dao;

import br.com.fiap.factory.ConnectionFactory;
import br.com.fiap.model.Transacao;
import java.sql.*;
import java.util.*;

public class TransacaoDAO {

  public void insert(Transacao t) {
    String sql =
        "INSERT INTO Transacao (ID_Transacao, ID_Conta, ID_Categoria, Valor, Tipo_Transacao, Descricao, Data_Transacao) VALUES (?, ?, ?, ?, ?, ?, ?)";

    try (Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

      stmt.setInt(1, t.getIdTransacao());
      stmt.setInt(2, t.getIdConta());
      stmt.setInt(3, t.getIdCategoria());
      stmt.setDouble(4, t.getValor());
      stmt.setString(5, t.getTipoTransacao());
      stmt.setString(6, t.getDescricao());
      stmt.setDate(7, new java.sql.Date(t.getDataTransacao().getTime()));

      stmt.executeUpdate();
      System.out.println("Transação inserida com sucesso!");
    } catch (SQLException e) {
      System.err.println("Erro ao inserir transação: " + e.getMessage());
    }
  }

  public List<Transacao> getAll() {
    List<Transacao> lista = new ArrayList<>();
    String sql = "SELECT * FROM Transacao";

    try (Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery()) {

      while (rs.next()) {
        Transacao t = new Transacao();
        t.setIdTransacao(rs.getInt("ID_Transacao"));
        t.setIdConta(rs.getInt("ID_Conta"));
        t.setIdCategoria(rs.getInt("ID_Categoria"));
        t.setValor(rs.getDouble("Valor"));
        t.setTipoTransacao(rs.getString("Tipo_Transacao"));
        t.setDescricao(rs.getString("Descricao"));
        t.setDataTransacao(rs.getDate("Data_Transacao"));
        lista.add(t);
      }
    } catch (SQLException e) {
      System.err.println("Erro ao consultar transações: " + e.getMessage());
    }
    return lista;
  }
}
