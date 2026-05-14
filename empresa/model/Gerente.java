package empresa.model;

import empresa.interfaces.Autenticavel;
import empresa.interfaces.Bonificacao;

// Representa um Gerente da empresa.
// Herda de Funcionario e implementa duas interfaces: Bonificacao e Autenticavel.
public class Gerente extends Funcionario implements Bonificacao, Autenticavel {

    // Atributo específico do Gerente; não existe nas outras classes de funcionário.
    private String senha;

    public Gerente(String nome, String cpf, double salarioBase, String senha) {
        super(nome, cpf, salarioBase);
        this.senha = senha;
    }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    // Regra: salário base acrescido de 30%.
    @Override
    public double calcularSalario() {
        return getSalarioBase() * 1.30;
    }

    // Regra: bônus equivale a 20% do salário base.
    @Override
    public double calcularBonus() {
        return getSalarioBase() * 0.20;
    }

    // Compara a senha informada com a senha armazenada e retorna o resultado.
    @Override
    public boolean login(String senha) {
        return this.senha.equals(senha);
    }

    // Sobrescreve o toString para incluir o tipo, o salário final e o bônus.
    @Override
    public String toString() {
        return "Nome: " + getNome() +
               "\nTipo: Gerente" +
               "\nCPF: " + getCpf() +
               "\nSalário Final: " + calcularSalario() +
               "\nBônus: " + calcularBonus();
    }
}
