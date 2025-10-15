package br.com.fiap;

import br.com.fiap.dao.*;
import br.com.fiap.factory.ConnectionFactory;
import br.com.fiap.model.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class Teste {
  public static void main(String[] args) {
    zerarDb();

    testarBanco();
    testarUsuario();
    testarConta();
    testarCategoria();
    testarTransacao();
    testarRelatorio();
  }

  public static void zerarDb() {
    System.out.println("\n--- Limpando dados do banco de dados (TRUNCATE) ---");

    // Ordem correta (filhas primeiro)
    String[] tabelas = {
      "TRANSACAO", "USUARIO_CONTA", "RELATORIOS", "CONTA", "CATEGORIAS", "BANCO", "USUARIO"
    };

    try (Connection conn = ConnectionFactory.getConnection()) {
      for (String tabela : tabelas) {
        String sql =
            "BEGIN EXECUTE IMMEDIATE 'TRUNCATE TABLE "
                + tabela
                + " CASCADE'; EXCEPTION WHEN OTHERS THEN NULL; END;";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
          stmt.executeUpdate();
          System.out.println("Tabela " + tabela + " truncada com sucesso!");
        } catch (SQLException e) {
          System.out.println("Aviso: não foi possível truncar " + tabela + " — " + e.getMessage());
        }
      }
      System.out.println("✅ Todas as tabelas foram limpas com sucesso!\n");
    } catch (SQLException e) {
      System.err.println("❌ Erro ao limpar banco: " + e.getMessage());
    }
  }

  // TESTE BANCO
  public static void testarBanco() {
    BancoDAO dao = new BancoDAO();

    try {
      System.out.println("\n--- Testando BancoDAO ---");
      System.out.println("\n--- Testando Insert ---");

      dao.insert(new Banco(1, "Banco do Brasil", "001", "Corrente"));
      dao.insert(new Banco(2, "Caixa Econômica", "104", "Poupança"));
      dao.insert(new Banco(3, "Bradesco", "237", "Corrente"));
      dao.insert(new Banco(4, "Itaú", "341", "Corrente"));
      dao.insert(new Banco(5, "Nubank", "260", "Digital"));

      System.out.println("\n--- Testando GetAll ---");

      List<Banco> bancos = dao.getAll();
      for (Banco b : bancos) {
        System.out.println(b);
      }
      System.out.println("\n--- Fim teste BancoDAO ---");

    } catch (Exception e) {
      System.out.println("Erro ao testar BancoDAO: " + e.getMessage());
    }
  }

  public static void testarUsuario() {
    UsuarioDAO dao = new UsuarioDAO();

    try {
      System.out.println("\n--- Testando UsuarioDAO ---");

      System.out.println("\n--- Testando Insert ---");

      dao.insert(
          new Usuario(
              1,
              "Ana Silva",
              "ana@email.com",
              "12345678900",
              "senha123",
              java.time.LocalDate.of(2024, 1, 1)));
      dao.insert(
          new Usuario(
              2,
              "Bruno Souza",
              "bruno@email.com",
              "98765432100",
              "senha456",
              java.time.LocalDate.of(2024, 2, 1)));
      dao.insert(
          new Usuario(
              3,
              "Carla Dias",
              "carla@email.com",
              "11122233344",
              "senha789",
              java.time.LocalDate.of(2024, 3, 1)));
      dao.insert(
          new Usuario(
              4,
              "Diego Alves",
              "diego@email.com",
              "55566677788",
              "senha999",
              java.time.LocalDate.of(2024, 4, 1)));
      dao.insert(
          new Usuario(
              5,
              "Elisa Martins",
              "elisa@email.com",
              "99988877766",
              "senha000",
              java.time.LocalDate.of(2024, 5, 1)));

      System.out.println("\n--- Testando GetAll ---");

      List<Usuario> usuarios = dao.getAll();
      for (Usuario u : usuarios) {
        System.out.println(u);
      }

      System.out.println("\n--- Fim teste UsuarioDAO ---");

    } catch (Exception e) {
      System.out.println("Erro ao testar UsuarioDAO: " + e.getMessage());
    }
  }

  // TESTE CONTA
  public static void testarConta() {
    ContaDAO dao = new ContaDAO();

    try {
      System.out.println("\n--- Testando ContaDAO ---");
      System.out.println("\n--- Testando Insert ---");

      dao.insert(
          new Conta(
              1,
              1,
              "Conta Corrente BB",
              "Corrente",
              1500.00,
              java.sql.Date.valueOf("2024-01-10"),
              1));
      dao.insert(
          new Conta(
              2, 2, "Poupança Caixa", "Poupança", 2000.00, java.sql.Date.valueOf("2024-02-10"), 2));
      dao.insert(
          new Conta(
              3, 3, "Conta Bradesco", "Corrente", 500.00, java.sql.Date.valueOf("2024-03-10"), 3));
      dao.insert(
          new Conta(
              4, 4, "Conta Itaú", "Corrente", 800.00, java.sql.Date.valueOf("2024-04-10"), 4));
      dao.insert(
          new Conta(
              5, 5, "Conta Nubank", "Digital", 3000.00, java.sql.Date.valueOf("2024-05-10"), 5));

      System.out.println("\n--- Testando GetAll ---");

      List<Conta> contas = dao.getAll();
      for (Conta c : contas) {
        System.out.println(c);
      }
      System.out.println("\n--- Fim teste ContaDAO ---");

    } catch (Exception e) {
      System.out.println("Erro ao testar ContaDAO: " + e.getMessage());
    }
  }

  // TESTE CATEGORIA
  public static void testarCategoria() {
    CategoriasDAO dao = new CategoriasDAO();

    try {
      System.out.println("\n--- Testando CategoriaDAO ---");
      System.out.println("\n--- Testando Insert ---");

      dao.insert(new Categorias(1, "Salário", "Receita", "Não"));
      dao.insert(new Categorias(2, "Alimentação", "Despesa", "Sim"));
      dao.insert(new Categorias(3, "Transporte", "Despesa", "Não"));
      dao.insert(new Categorias(4, "Investimentos", "Receita", "Não"));
      dao.insert(new Categorias(5, "Lazer", "Despesa", "Sim"));

      System.out.println("\n--- Testando GetAll ---");

      List<Categorias> categorias = dao.getAll();
      for (Categorias c : categorias) {
        System.out.println(c);
      }
      System.out.println("\n--- Fim teste CategoriaDAO ---");

    } catch (Exception e) {
      System.out.println("Erro ao testar CategoriaDAO: " + e.getMessage());
    }
  }

  // TESTE TRANSACAO
  public static void testarTransacao() {
    TransacaoDAO dao = new TransacaoDAO();

    try {
      System.out.println("\n--- Testando TransacaoDAO ---");
      System.out.println("\n--- Testando Insert ---");

      dao.insert(
          new Transacao(
              1, 1, 1, 3500.00, "Crédito", "Salário mensal", java.sql.Date.valueOf("2024-06-01")));
      dao.insert(
          new Transacao(
              2, 1, 2, 120.50, "Débito", "Supermercado", java.sql.Date.valueOf("2024-06-05")));
      dao.insert(
          new Transacao(3, 3, 3, 50.00, "Débito", "Ônibus", java.sql.Date.valueOf("2024-06-07")));
      dao.insert(
          new Transacao(
              4,
              4,
              4,
              400.00,
              "Crédito",
              "Retorno de investimento",
              java.sql.Date.valueOf("2024-06-10")));
      dao.insert(
          new Transacao(5, 5, 5, 100.00, "Débito", "Cinema", java.sql.Date.valueOf("2024-06-12")));

      System.out.println("\n--- Testando GetAll ---");

      List<Transacao> transacoes = dao.getAll();
      for (Transacao t : transacoes) {
        System.out.println(t);
      }
      System.out.println("\n--- Fim teste TransacaoDAO ---");

    } catch (Exception e) {
      System.out.println("Erro ao testar TransacaoDAO: " + e.getMessage());
    }
  }

  // TESTE RELATORIO
  public static void testarRelatorio() {
    RelatoriosDAO dao = new RelatoriosDAO();

    try {
      System.out.println("\n--- Testando RelatorioDAO ---");
      System.out.println("\n--- Testando Insert ---");

      dao.insert(new Relatorios(1, 1, java.sql.Date.valueOf("2024-07-01"), "Mensal"));
      dao.insert(new Relatorios(2, 2, java.sql.Date.valueOf("2024-07-15"), "Semanal"));
      dao.insert(new Relatorios(3, 3, java.sql.Date.valueOf("2024-07-20"), "Diário"));
      dao.insert(new Relatorios(4, 4, java.sql.Date.valueOf("2024-07-25"), "Mensal"));
      dao.insert(new Relatorios(5, 5, java.sql.Date.valueOf("2024-07-30"), "Anual"));

      System.out.println("\n--- Testando GetAll ---");

      List<Relatorios> relatorios = dao.getAll();
      for (Relatorios r : relatorios) {
        System.out.println(r);
      }
      System.out.println("\n--- Fim teste RelatorioDAO ---");

    } catch (Exception e) {
      System.out.println("Erro ao testar RelatorioDAO: " + e.getMessage());
    }
  }
}
