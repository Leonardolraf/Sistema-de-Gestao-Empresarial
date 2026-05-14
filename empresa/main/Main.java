package empresa.main;

import java.util.Scanner;

import empresa.model.Funcionario;
import empresa.model.Gerente;
import empresa.services.EmpresaService;
import empresa.utils.FormatadorMoeda;

// Classe principal do sistema. Responsável pela interface textual com o usuário.
// Não contém regras de negócio; apenas lê entradas e chama métodos do EmpresaService.
public class Main {

    // Scanner único para leitura de toda a aplicação.
    private static Scanner scanner = new Scanner(System.in);

    // Instância única do serviço, mantendo a mesma lista de funcionários durante a execução.
    private static EmpresaService empresa = new EmpresaService();

    public static void main(String[] args) {
        int opcao = -1;

        // Repete a exibição do menu até o usuário escolher a opção 0.
        while (opcao != 0) {
            exibirMenu();
            opcao = lerOpcao();

            switch (opcao) {
                case 1: cadastrarCLT();           break;
                case 2: cadastrarPJ();            break;
                case 3: cadastrarGerente();       break;
                case 4: empresa.listarFuncionarios(); break;
                case 5: calcularFolha();          break;
                case 6: realizarLoginGerente();   break;
                case 7: buscarPorCpf();           break;
                case 0: System.out.println("\nEncerrando o sistema. Até logo!"); break;
                default: System.out.println("\nOpção inválida. Tente novamente.");
            }
        }

        scanner.close();
    }

    // Exibe o menu principal de opções no terminal.
    private static void exibirMenu() {
        System.out.println("\n==============================");
        System.out.println(" SISTEMA EMPRESARIAL JAVA");
        System.out.println("==============================\n");
        System.out.println("1 - Cadastrar Funcionário CLT");
        System.out.println("2 - Cadastrar Funcionário PJ");
        System.out.println("3 - Cadastrar Gerente");
        System.out.println("4 - Listar Funcionários");
        System.out.println("5 - Calcular Folha Salarial");
        System.out.println("6 - Realizar Login de Gerente");
        System.out.println("7 - Buscar Funcionário por CPF");
        System.out.println("0 - Sair\n");
        System.out.print("Escolha uma opção: ");
    }

    // Lê a opção digitada pelo usuário.
    // Retorna -1 caso a entrada não seja um número, para cair no caso default do switch.
    private static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Solicita os dados de um funcionário CLT e o cadastra.
    // Verifica o CPF antes de pedir o salário, evitando entrada desnecessária quando já existe.
    private static void cadastrarCLT() {
        System.out.println("\n--- CADASTRO FUNCIONÁRIO CLT ---");
        System.out.println("\nDigite o nome:");
        String nome = scanner.nextLine();
        System.out.println("\nDigite o CPF:");
        String cpf = scanner.nextLine();

        if (empresa.cpfJaCadastrado(cpf)) {
            System.out.println("\nJá existe um funcionário cadastrado com este CPF!");
            return;
        }

        System.out.println("\nDigite o salário base:");
        double salario = Double.parseDouble(scanner.nextLine().replace(",", "."));

        empresa.cadastrarCLT(nome, cpf, salario);
        System.out.println("\nFuncionário CLT cadastrado com sucesso!");
    }

    // Solicita os dados de um funcionário PJ e o cadastra.
    // Verifica o CPF antes de pedir o salário, evitando entrada desnecessária quando já existe.
    private static void cadastrarPJ() {
        System.out.println("\n--- CADASTRO FUNCIONÁRIO PJ ---");
        System.out.println("\nDigite o nome:");
        String nome = scanner.nextLine();
        System.out.println("\nDigite o CPF:");
        String cpf = scanner.nextLine();

        if (empresa.cpfJaCadastrado(cpf)) {
            System.out.println("\nJá existe um funcionário cadastrado com este CPF!");
            return;
        }

        System.out.println("\nDigite o salário base:");
        double salario = Double.parseDouble(scanner.nextLine().replace(",", "."));

        empresa.cadastrarPJ(nome, cpf, salario);
        System.out.println("\nFuncionário PJ cadastrado com sucesso!");
    }

    // Solicita os dados de um Gerente, incluindo a senha, e o cadastra.
    // Verifica o CPF antes de pedir os demais dados, evitando entrada desnecessária quando já existe.
    private static void cadastrarGerente() {
        System.out.println("\n--- CADASTRO GERENTE ---");
        System.out.println("\nDigite o nome:");
        String nome = scanner.nextLine();
        System.out.println("\nDigite o CPF:");
        String cpf = scanner.nextLine();

        if (empresa.cpfJaCadastrado(cpf)) {
            System.out.println("\nJá existe um funcionário cadastrado com este CPF!");
            return;
        }

        System.out.println("\nDigite o salário base:");
        double salario = Double.parseDouble(scanner.nextLine().replace(",", "."));
        System.out.println("\nDigite a senha do gerente:");
        String senha = scanner.nextLine();

        empresa.cadastrarGerente(nome, cpf, salario, senha);
        System.out.println("\nGerente cadastrado com sucesso!");
    }

    // Solicita o total da folha ao serviço e exibe o valor formatado em reais.
    private static void calcularFolha() {
        double total = empresa.calcularFolhaSalarial();
        System.out.println("\nFolha salarial total da empresa: " + FormatadorMoeda.formatar(total));
    }

    // Realiza o login de um gerente.
    // Primeiro localiza o gerente pelo CPF; em seguida valida a senha pelo método login.
    private static void realizarLoginGerente() {
        System.out.println("\n--- LOGIN DE GERENTE ---");
        System.out.println("\nDigite o CPF do gerente:");
        String cpf = scanner.nextLine();

        Gerente gerente = empresa.buscarGerentePorCpf(cpf);

        if (gerente == null) {
            System.out.println("\nGerente não encontrado!");
            return;
        }

        System.out.println("\nDigite a senha:");
        String senha = scanner.nextLine();

        if (gerente.login(senha)) {
            System.out.println("\nLogin realizado com sucesso!");
        } else {
            System.out.println("\nSenha incorreta!");
        }
    }

    // Realiza a busca de um funcionário pelo CPF e exibe seus dados.
    private static void buscarPorCpf() {
        System.out.println("\n--- BUSCA POR CPF ---");
        System.out.println("\nDigite o CPF:");
        String cpf = scanner.nextLine();

        Funcionario f = empresa.buscarPorCpf(cpf);

        if (f == null) {
            System.out.println("\nFuncionário não encontrado!");
            return;
        }

        System.out.println("\n==============================");
        System.out.println(" DADOS DO FUNCIONÁRIO");
        System.out.println("==============================\n");
        System.out.println(f.toString());
    }
}
