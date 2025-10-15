package br.com.fiap.dao;

import br.com.fiap.factory.ConnectionFactory;
import br.com.fiap.model.Conta;
import java.sql.*;
import java.util.*;

public class ContaDAO {

  public void insert(Conta conta) {
    String sql =
        "INSERT INTO Conta (ID_Conta, ID_Usuario, Nome_Conta, Tipo_Conta, Saldo_Inicial, Data_Abertura, ID_Banco) VALUES (?, ?, ?, ?, ?, ?, ?)";

    try (Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

      stmt.setInt(1, conta.getIdConta());
      stmt.setInt(2, conta.getIdUsuario());
      stmt.setString(3, conta.getNomeConta());
      stmt.setString(4, conta.getTipoConta());
      stmt.setDouble(5, conta.getSaldoInicial());
      stmt.setDate(6, new java.sql.Date(conta.getDataAbertura().getTime()));
      stmt.setInt(7, conta.getIdBanco());

      stmt.executeUpdate();
      System.out.println("Conta inserida com sucesso!");
    } catch (SQLException e) {
      System.err.println("Erro ao inserir conta: " + e.getMessage());
    }
  }

  public List<Conta> getAll() {
    List<Conta> lista = new ArrayList<>();
    String sql = "SELECT * FROM Conta";

    try (Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery()) {

      while (rs.next()) {
        Conta c = new Conta();
        c.setIdConta(rs.getInt("ID_Conta"));
        c.setIdUsuario(rs.getInt("ID_Usuario"));
        c.setNomeConta(rs.getString("Nome_Conta"));
        c.setTipoConta(rs.getString("Tipo_Conta"));
        c.setSaldoInicial(rs.getDouble("Saldo_Inicial"));
        c.setDataAbertura(rs.getDate("Data_Abertura"));
        c.setIdBanco(rs.getInt("ID_Banco"));
        lista.add(c);
      }
    } catch (SQLException e) {
      System.err.println("Erro ao consultar contas: " + e.getMessage());
    }
    return lista;
  }
}
