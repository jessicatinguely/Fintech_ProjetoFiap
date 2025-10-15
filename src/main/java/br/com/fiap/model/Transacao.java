package br.com.fiap.model;

import java.util.Date;

public class Transacao {
  private int idTransacao;
  private int idConta;
  private int idCategoria;
  private double valor;
  private String tipoTransacao;
  private String descricao;
  private Date dataTransacao;

  public Transacao() {}

  public Transacao(
      int idTransacao,
      int idConta,
      int idCategoria,
      double valor,
      String tipoTransacao,
      String descricao,
      Date dataTransacao) {
    this.idTransacao = idTransacao;
    this.idConta = idConta;
    this.idCategoria = idCategoria;
    this.valor = valor;
    this.tipoTransacao = tipoTransacao;
    this.descricao = descricao;
    this.dataTransacao = dataTransacao;
  }

  // Getters e Setters
  public int getIdTransacao() {
    return idTransacao;
  }

  public void setIdTransacao(int idTransacao) {
    this.idTransacao = idTransacao;
  }

  public int getIdConta() {
    return idConta;
  }

  public void setIdConta(int idConta) {
    this.idConta = idConta;
  }

  public int getIdCategoria() {
    return idCategoria;
  }

  public void setIdCategoria(int idCategoria) {
    this.idCategoria = idCategoria;
  }

  public double getValor() {
    return valor;
  }

  public void setValor(double valor) {
    this.valor = valor;
  }

  public String getTipoTransacao() {
    return tipoTransacao;
  }

  public void setTipoTransacao(String tipoTransacao) {
    this.tipoTransacao = tipoTransacao;
  }

  public String getDescricao() {
    return descricao;
  }

  public void setDescricao(String descricao) {
    this.descricao = descricao;
  }

  public Date getDataTransacao() {
    return dataTransacao;
  }

  public void setDataTransacao(Date dataTransacao) {
    this.dataTransacao = dataTransacao;
  }

  @Override
  public String toString() {
    return "Transacao [idTransacao="
        + idTransacao
        + ", valor="
        + valor
        + ", tipoTransacao="
        + tipoTransacao
        + ", descricao="
        + descricao
        + ", dataTransacao="
        + dataTransacao
        + "]";
  }
}
