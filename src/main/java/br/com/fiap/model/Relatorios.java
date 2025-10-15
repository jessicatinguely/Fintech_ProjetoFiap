package br.com.fiap.model;

import java.util.Date;

public class Relatorios {
  private int idRelatorio;
  private int idUsuario;
  private Date dataGeracao;
  private String tipoRelatorio;

  public Relatorios() {}

  public Relatorios(int idRelatorio, int idUsuario, Date dataGeracao, String tipoRelatorio) {
    this.idRelatorio = idRelatorio;
    this.idUsuario = idUsuario;
    this.dataGeracao = dataGeracao;
    this.tipoRelatorio = tipoRelatorio;
  }

  public int getIdRelatorio() {
    return idRelatorio;
  }

  public void setIdRelatorio(int idRelatorio) {
    this.idRelatorio = idRelatorio;
  }

  public int getIdUsuario() {
    return idUsuario;
  }

  public void setIdUsuario(int idUsuario) {
    this.idUsuario = idUsuario;
  }

  public Date getDataGeracao() {
    return dataGeracao;
  }

  public void setDataGeracao(Date dataGeracao) {
    this.dataGeracao = dataGeracao;
  }

  public String getTipoRelatorio() {
    return tipoRelatorio;
  }

  public void setTipoRelatorio(String tipoRelatorio) {
    this.tipoRelatorio = tipoRelatorio;
  }

  @Override
  public String toString() {
    return "Relatorio [idRelatorio="
        + idRelatorio
        + ", dataGeracao="
        + dataGeracao
        + ", tipoRelatorio="
        + tipoRelatorio
        + "]";
  }
}
