package empresa.model;

// Representa um funcionário Pessoa Jurídica.
// Herda de Funcionario, mas não implementa Bonificacao porque não recebe bônus.
public class FuncionarioPJ extends Funcionario {

    public FuncionarioPJ(String nome, String cpf, double salarioBase) {
        super(nome, cpf, salarioBase);
    }

    // Regra: salário final é igual ao salário base, sem acréscimo.
    @Override
    public double calcularSalario() {
        return getSalarioBase();
    }

    // Sobrescreve o toString para incluir o tipo e o salário final.
    // O bônus é exibido como 0.0 apenas para manter o formato padrão da listagem.
    @Override
    public String toString() {
        return "Nome: " + getNome() +
               "\nTipo: PJ" +
               "\nCPF: " + getCpf() +
               "\nSalário Final: " + calcularSalario() +
               "\nBônus: 0.0";
    }
}
