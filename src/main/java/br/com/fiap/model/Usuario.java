package br.com.fiap.model;

import java.time.LocalDate;

public class Usuario {

  private int idUsuario;
  private String nome;
  private String email;
  private String cpfCnpj;
  private String senha;
  private LocalDate dataCadastro;

  // Construtor vazio
  public Usuario() {}

  // Construtor completo
  public Usuario(
      int idUsuario,
      String nome,
      String email,
      String cpfCnpj,
      String senha,
      LocalDate dataCadastro) {
    this.idUsuario = idUsuario;
    this.nome = nome;
    this.email = email;
    this.cpfCnpj = cpfCnpj;
    this.senha = senha;
    this.dataCadastro = dataCadastro;
  }

  // Getters e Setters
  public int getIdUsuario() {
    return idUsuario;
  }

  public void setIdUsuario(int idUsuario) {
    this.idUsuario = idUsuario;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getCpfCnpj() {
    return cpfCnpj;
  }

  public void setCpfCnpj(String cpfCnpj) {
    this.cpfCnpj = cpfCnpj;
  }

  public String getSenha() {
    return senha;
  }

  public void setSenha(String senha) {
    this.senha = senha;
  }

  public LocalDate getDataCadastro() {
    return dataCadastro;
  }

  public void setDataCadastro(LocalDate dataCadastro) {
    this.dataCadastro = dataCadastro;
  }

  @Override
  public String toString() {
    return "Usuario [idUsuario="
        + idUsuario
        + ", nome="
        + nome
        + ", email="
        + email
        + ", cpfCnpj="
        + cpfCnpj
        + ", dataCadastro="
        + dataCadastro
        + "]";
  }
}
