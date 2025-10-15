package br.com.fiap.model;

public class Categorias {
  private int idCategoria;
  private String nomeCategoria;
  private String tipoDespesa;
  private String dividirDespesa;

  public Categorias() {}

  public Categorias(
      int idCategoria, String nomeCategoria, String tipoDespesa, String dividirDespesa) {
    this.idCategoria = idCategoria;
    this.nomeCategoria = nomeCategoria;
    this.tipoDespesa = tipoDespesa;
    this.dividirDespesa = dividirDespesa;
  }

  public int getIdCategoria() {
    return idCategoria;
  }

  public void setIdCategoria(int idCategoria) {
    this.idCategoria = idCategoria;
  }

  public String getNomeCategoria() {
    return nomeCategoria;
  }

  public void setNomeCategoria(String nomeCategoria) {
    this.nomeCategoria = nomeCategoria;
  }

  public String getTipoDespesa() {
    return tipoDespesa;
  }

  public void setTipoDespesa(String tipoDespesa) {
    this.tipoDespesa = tipoDespesa;
  }

  public String getDividirDespesa() {
    return dividirDespesa;
  }

  public void setDividirDespesa(String dividirDespesa) {
    this.dividirDespesa = dividirDespesa;
  }

  @Override
  public String toString() {
    return "Categorias [idCategoria="
        + idCategoria
        + ", nomeCategoria="
        + nomeCategoria
        + ", tipoDespesa="
        + tipoDespesa
        + ", dividirDespesa="
        + dividirDespesa
        + "]";
  }
}
