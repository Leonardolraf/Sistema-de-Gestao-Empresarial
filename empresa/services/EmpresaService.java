package empresa.services;

import java.util.ArrayList;

import empresa.interfaces.Bonificacao;
import empresa.model.Funcionario;
import empresa.model.FuncionarioCLT;
import empresa.model.FuncionarioPJ;
import empresa.model.Gerente;

// Camada de serviço responsável pelas regras de negócio e pelo armazenamento dos funcionários.
public class EmpresaService {

    // Lista única que armazena todos os tipos de funcionário.
    // Por polimorfismo, aceita instâncias de FuncionarioCLT, FuncionarioPJ e Gerente.
    private ArrayList<Funcionario> funcionarios = new ArrayList<>();

    // Componente responsável por persistir e carregar a lista do arquivo de texto.
    private PersistenciaService persistencia = new PersistenciaService();

    // Construtor: ao iniciar o serviço, carrega automaticamente os dados salvos anteriormente.
    public EmpresaService() {
        this.funcionarios = persistencia.carregar();
    }

    // Verifica se já existe um funcionário cadastrado com o CPF informado.
    public boolean cpfJaCadastrado(String cpf) {
        for (Funcionario f : funcionarios) {
            if (f.getCpf().equals(cpf)) {
                return true;
            }
        }
        return false;
    }

    // ===== Sobrecarga do método cadastrarFuncionario =====
    // O mesmo nome de método é usado com diferentes quantidades de parâmetros.

    // Cadastra um funcionário apenas com o nome.
    public void cadastrarFuncionario(String nome) {
        funcionarios.add(new FuncionarioCLT(nome, "", 0.0));
        persistencia.salvar(funcionarios);
    }

    // Cadastra um funcionário com nome e CPF.
    public void cadastrarFuncionario(String nome, String cpf) {
        funcionarios.add(new FuncionarioCLT(nome, cpf, 0.0));
        persistencia.salvar(funcionarios);
    }

    // Cadastra um funcionário com nome, CPF e salário base.
    public void cadastrarFuncionario(String nome, String cpf, double salario) {
        funcionarios.add(new FuncionarioCLT(nome, cpf, salario));
        persistencia.salvar(funcionarios);
    }

    // ===== Métodos específicos para cada tipo de funcionário =====
    // Lançam IllegalArgumentException quando o CPF já existe na base.
    // Após o cadastro, os dados são salvos automaticamente no arquivo.

    public void cadastrarCLT(String nome, String cpf, double salarioBase) {
        if (cpfJaCadastrado(cpf)) {
            throw new IllegalArgumentException("Já existe um funcionário cadastrado com este CPF.");
        }
        funcionarios.add(new FuncionarioCLT(nome, cpf, salarioBase));
        persistencia.salvar(funcionarios);
    }

    public void cadastrarPJ(String nome, String cpf, double salarioBase) {
        if (cpfJaCadastrado(cpf)) {
            throw new IllegalArgumentException("Já existe um funcionário cadastrado com este CPF.");
        }
        funcionarios.add(new FuncionarioPJ(nome, cpf, salarioBase));
        persistencia.salvar(funcionarios);
    }

    public void cadastrarGerente(String nome, String cpf, double salarioBase, String senha) {
        if (cpfJaCadastrado(cpf)) {
            throw new IllegalArgumentException("Já existe um funcionário cadastrado com este CPF.");
        }
        funcionarios.add(new Gerente(nome, cpf, salarioBase, senha));
        persistencia.salvar(funcionarios);
    }

    // Percorre a lista e exibe os dados de cada funcionário.
    // O método toString chamado é resolvido em tempo de execução conforme o tipo real do objeto.
    public void listarFuncionarios() {
        if (funcionarios.isEmpty()) {
            System.out.println("\nNenhum funcionário cadastrado.");
            return;
        }

        System.out.println("\n==============================");
        System.out.println(" LISTA DE FUNCIONÁRIOS");
        System.out.println("==============================");

        for (Funcionario f : funcionarios) {
            System.out.println();
            System.out.println(f.toString());
            System.out.println("\n----------------------------");
        }
    }

    // Calcula a soma dos salários finais de todos os funcionários.
    // O método calcularSalario é polimórfico: executa a versão correta para cada subclasse.
    public double calcularFolhaSalarial() {
        double total = 0.0;
        for (Funcionario f : funcionarios) {
            total += f.calcularSalario();
        }
        return total;
    }

    // Procura um Gerente pelo CPF informado.
    // Usa instanceof para verificar o tipo e cast para tratá-lo como Gerente.
    public Gerente buscarGerentePorCpf(String cpf) {
        for (Funcionario f : funcionarios) {
            if (f instanceof Gerente && f.getCpf().equals(cpf)) {
                return (Gerente) f;
            }
        }
        return null;
    }

    // Procura um funcionário pelo CPF, independentemente do tipo.
    public Funcionario buscarPorCpf(String cpf) {
        for (Funcionario f : funcionarios) {
            if (f.getCpf().equals(cpf)) {
                return f;
            }
        }
        return null;
    }

    // Soma os bônus dos funcionários que implementam a interface Bonificacao.
    // Usa instanceof para identificar e cast para acessar o método calcularBonus.
    public double calcularTotalBonus() {
        double total = 0.0;
        for (Funcionario f : funcionarios) {
            if (f instanceof Bonificacao) {
                Bonificacao b = (Bonificacao) f;
                total += b.calcularBonus();
            }
        }
        return total;
    }

    public ArrayList<Funcionario> getFuncionarios() {
        return funcionarios;
    }
}
