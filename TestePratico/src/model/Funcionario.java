package model;

/**
 * @author Kalidsa Oliveira
 * Teste Prático de Programação -> Classe Funcionario
 * Data: 14/04/2026
 */


import java.math.BigDecimal;
import java.time.LocalDate;

public class Funcionario extends Pessoa {

  private BigDecimal salario;
  private String funcao;

  public Funcionario() {
  }

  public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
    super(nome,dataNascimento);
    this.salario = salario;
    this.funcao = funcao;
  }

  public BigDecimal getSalario() {
      return salario;
  }
  public void setSalario(BigDecimal salario) {
      this.salario = salario;
  }
  public String getFuncao() {
      return funcao;
  }
  public void setFuncao(String funcao) {
      this.funcao = funcao;
  }

}