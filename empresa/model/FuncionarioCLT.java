package empresa.model;

import empresa.interfaces.Bonificacao;

// Representa um funcionário regido pela CLT.
// Herda de Funcionario e implementa Bonificacao por ter direito a bônus.
public class FuncionarioCLT extends Funcionario implements Bonificacao {

    public FuncionarioCLT(String nome, String cpf, double salarioBase) {
        super(nome, cpf, salarioBase);
    }

    // Regra: salário base acrescido de 10%.
    @Override
    public double calcularSalario() {
        return getSalarioBase() * 1.10;
    }

    // Regra: bônus equivale a 5% do salário base.
    @Override
    public double calcularBonus() {
        return getSalarioBase() * 0.05;
    }

    // Sobrescreve o toString para incluir o tipo, o salário final e o bônus.
    @Override
    public String toString() {
        return "Nome: " + getNome() +
               "\nTipo: CLT" +
               "\nCPF: " + getCpf() +
               "\nSalário Final: " + calcularSalario() +
               "\nBônus: " + calcularBonus();
    }
}
