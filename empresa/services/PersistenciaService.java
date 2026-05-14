package empresa.services;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import empresa.model.Funcionario;
import empresa.model.FuncionarioCLT;
import empresa.model.FuncionarioPJ;
import empresa.model.Gerente;

// Classe responsável por persistir a lista de funcionários em um arquivo de texto.
// O formato adotado é CSV simples, com campos separados por ponto e vírgula.
public class PersistenciaService {

    // Nome do arquivo onde os dados são gravados; fica na pasta raiz do projeto.
    private static final String ARQUIVO = "funcionarios.txt";

    // Caractere usado para separar os campos em cada linha.
    private static final String SEPARADOR = ";";

    // Grava a lista informada no arquivo, substituindo o conteúdo anterior.
    // Cada funcionário ocupa uma linha; o primeiro campo identifica o tipo (CLT, PJ ou GERENTE).
    public void salvar(ArrayList<Funcionario> funcionarios) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO))) {
            for (Funcionario f : funcionarios) {
                writer.write(formatarLinha(f));
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("\nErro ao salvar os dados: " + e.getMessage());
        }
    }

    // Lê o arquivo e retorna a lista de funcionários reconstruída.
    // Caso o arquivo não exista, retorna uma lista vazia.
    public ArrayList<Funcionario> carregar() {
        ArrayList<Funcionario> funcionarios = new ArrayList<>();
        File arquivo = new File(ARQUIVO);

        if (!arquivo.exists()) {
            return funcionarios;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.trim().isEmpty()) continue;
                Funcionario f = interpretarLinha(linha);
                if (f != null) {
                    funcionarios.add(f);
                }
            }
        } catch (IOException e) {
            System.out.println("\nErro ao carregar os dados: " + e.getMessage());
        }

        return funcionarios;
    }

    // Monta a linha de texto correspondente ao funcionário, conforme o tipo.
    // Usa instanceof para diferenciar e cast para acessar o atributo senha do Gerente.
    private String formatarLinha(Funcionario f) {
        if (f instanceof Gerente) {
            Gerente g = (Gerente) f;
            return "GERENTE" + SEPARADOR + g.getNome() + SEPARADOR + g.getCpf()
                    + SEPARADOR + g.getSalarioBase() + SEPARADOR + g.getSenha();
        } else if (f instanceof FuncionarioCLT) {
            return "CLT" + SEPARADOR + f.getNome() + SEPARADOR + f.getCpf()
                    + SEPARADOR + f.getSalarioBase();
        } else {
            return "PJ" + SEPARADOR + f.getNome() + SEPARADOR + f.getCpf()
                    + SEPARADOR + f.getSalarioBase();
        }
    }

    // Recebe uma linha do arquivo e instancia o tipo de funcionário correspondente.
    // Retorna null se o formato da linha for inválido.
    private Funcionario interpretarLinha(String linha) {
        String[] campos = linha.split(SEPARADOR);

        try {
            String tipo = campos[0];
            String nome = campos[1];
            String cpf = campos[2];
            double salarioBase = Double.parseDouble(campos[3]);

            switch (tipo) {
                case "CLT":
                    return new FuncionarioCLT(nome, cpf, salarioBase);
                case "PJ":
                    return new FuncionarioPJ(nome, cpf, salarioBase);
                case "GERENTE":
                    String senha = campos[4];
                    return new Gerente(nome, cpf, salarioBase, senha);
                default:
                    return null;
            }
        } catch (Exception e) {
            return null;
        }
    }
}
