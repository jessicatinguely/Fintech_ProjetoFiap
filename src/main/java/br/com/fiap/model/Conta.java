package br.com.fiap.model;

import java.util.Date;

public class Conta {
  private int idConta;
  private int idUsuario;
  private String nomeConta;
  private String tipoConta;
  private double saldoInicial;
  private Date dataAbertura;
  private int idBanco;

  public Conta() {}

  public Conta(
      int idConta,
      int idUsuario,
      String nomeConta,
      String tipoConta,
      double saldoInicial,
      Date dataAbertura,
      int idBanco) {
    this.idConta = idConta;
    this.idUsuario = idUsuario;
    this.nomeConta = nomeConta;
    this.tipoConta = tipoConta;
    this.saldoInicial = saldoInicial;
    this.dataAbertura = dataAbertura;
    this.idBanco = idBanco;
  }

  // Getters e Setters
  public int getIdConta() {
    return idConta;
  }

  public void setIdConta(int idConta) {
    this.idConta = idConta;
  }

  public int getIdUsuario() {
    return idUsuario;
  }

  public void setIdUsuario(int idUsuario) {
    this.idUsuario = idUsuario;
  }

  public String getNomeConta() {
    return nomeConta;
  }

  public void setNomeConta(String nomeConta) {
    this.nomeConta = nomeConta;
  }

  public String getTipoConta() {
    return tipoConta;
  }

  public void setTipoConta(String tipoConta) {
    this.tipoConta = tipoConta;
  }

  public double getSaldoInicial() {
    return saldoInicial;
  }

  public void setSaldoInicial(double saldoInicial) {
    this.saldoInicial = saldoInicial;
  }

  public Date getDataAbertura() {
    return dataAbertura;
  }

  public void setDataAbertura(Date dataAbertura) {
    this.dataAbertura = dataAbertura;
  }

  public int getIdBanco() {
    return idBanco;
  }

  public void setIdBanco(int idBanco) {
    this.idBanco = idBanco;
  }

  @Override
  public String toString() {
    return "Conta [idConta="
        + idConta
        + ", nomeConta="
        + nomeConta
        + ", tipoConta="
        + tipoConta
        + ", saldoInicial="
        + saldoInicial
        + ", dataAbertura="
        + dataAbertura
        + ", idBanco="
        + idBanco
        + "]";
  }
}
