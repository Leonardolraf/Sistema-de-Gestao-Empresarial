package empresa.model;

// Classe abstrata que representa um funcionário genérico.
// Não pode ser instanciada diretamente; serve como base para CLT, PJ e Gerente.
public abstract class Funcionario {

    // Atributos privados garantem o encapsulamento.
    // O acesso externo só é permitido por meio dos getters e setters.
    private String nome;
    private String cpf;
    private double salarioBase;

    public Funcionario(String nome, String cpf, double salarioBase) {
        this.nome = nome;
        this.cpf = cpf;
        this.salarioBase = salarioBase;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public double getSalarioBase() { return salarioBase; }
    public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }

    // Método abstrato: cada subclasse deve fornecer sua própria regra de cálculo de salário.
    public abstract double calcularSalario();

    // Retorna a representação textual padrão do funcionário.
    // As subclasses sobrescrevem este método para incluir dados específicos.
    @Override
    public String toString() {
        return "Nome: " + nome +
               "\nCPF: " + cpf +
               "\nSalário Base: " + salarioBase;
    }
}
