package br.com.fiap.dao;

import br.com.fiap.factory.ConnectionFactory;
import br.com.fiap.model.Banco;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BancoDAO {

  public void insert(Banco banco) {
    String sql =
        "INSERT INTO Banco (ID_Banco, Nome_Banco, Codigo_Banco, Tipo_Conta) VALUES (?, ?, ?, ?)";

    try (Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

      stmt.setInt(1, banco.getIdBanco());
      stmt.setString(2, banco.getNomeBanco());
      stmt.setString(3, banco.getCodigoBanco());
      stmt.setString(4, banco.getTipoConta());
      stmt.executeUpdate();

      System.out.println("Banco inserido com sucesso!");

    } catch (SQLException e) {
      System.err.println("Erro ao inserir banco: " + e.getMessage());
    }
  }

  public List<Banco> getAll() {
    List<Banco> lista = new ArrayList<>();
    String sql = "SELECT * FROM Banco";

    try (Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery()) {

      while (rs.next()) {
        Banco banco = new Banco();
        banco.setIdBanco(rs.getInt("ID_Banco"));
        banco.setNomeBanco(rs.getString("Nome_Banco"));
        banco.setCodigoBanco(rs.getString("Codigo_Banco"));
        banco.setTipoConta(rs.getString("Tipo_Conta"));
        lista.add(banco);
      }

    } catch (SQLException e) {
      System.err.println("Erro ao consultar bancos: " + e.getMessage());
    }
    return lista;
  }
}
