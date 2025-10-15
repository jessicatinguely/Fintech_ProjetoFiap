package br.com.fiap.model;

public class Banco {
  private int idBanco;
  private String nomeBanco;
  private String codigoBanco;
  private String tipoConta;

  public Banco() {}

  public Banco(int idBanco, String nomeBanco, String codigoBanco, String tipoConta) {
    this.idBanco = idBanco;
    this.nomeBanco = nomeBanco;
    this.codigoBanco = codigoBanco;
    this.tipoConta = tipoConta;
  }

  public int getIdBanco() {
    return idBanco;
  }

  public void setIdBanco(int idBanco) {
    this.idBanco = idBanco;
  }

  public String getNomeBanco() {
    return nomeBanco;
  }

  public void setNomeBanco(String nomeBanco) {
    this.nomeBanco = nomeBanco;
  }

  public String getCodigoBanco() {
    return codigoBanco;
  }

  public void setCodigoBanco(String codigoBanco) {
    this.codigoBanco = codigoBanco;
  }

  public String getTipoConta() {
    return tipoConta;
  }

  public void setTipoConta(String tipoConta) {
    this.tipoConta = tipoConta;
  }

  @Override
  public String toString() {
    return "Banco [idBanco="
        + idBanco
        + ", nomeBanco="
        + nomeBanco
        + ", codigoBanco="
        + codigoBanco
        + ", tipoConta="
        + tipoConta
        + "]";
  }
}
