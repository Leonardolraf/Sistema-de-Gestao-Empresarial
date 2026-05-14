# Sistema de Gestão Empresarial

**Universidade Católica de Brasília - UCB**
**Disciplina:** Programação Orientada a Objetos
**Data:** 13/05/2026

**Alunos:**
- Leonardo Rodrigues Amorim Filho
- Caio Eduardo Moura dos Santos
- Caio Monte Lopes
- Caio Gabriel Timotio Rodrigues de Lima

---

## Descrição do Projeto

Sistema de gerenciamento de funcionários desenvolvido em Java, baseado nos princípios de Programação Orientada a Objetos (POO). O sistema permite o cadastro de funcionários de três tipos diferentes (CLT, PJ e Gerente), com regras específicas de cálculo de salário e bônus para cada um, além de oferecer autenticação restrita ao Gerente.

O projeto inclui um sistema de **persistência de dados** que registra automaticamente todos os funcionários cadastrados em um arquivo de texto (`funcionarios.txt`), permitindo que as informações sejam recuperadas mesmo após o encerramento e reinício do programa.

A arquitetura segue o padrão de separação em camadas, com pacotes organizados por responsabilidade: modelo, interfaces, serviços, utilitários e a classe principal de interação com o usuário.

---

## Arquitetura do Sistema

O sistema é composto por **9 classes Java** organizadas em **5 pacotes**, distribuídos em quatro camadas lógicas:

### Camada de Modelo (Entidades)

- **`Funcionario`** (classe abstrata): Classe base que define os atributos e comportamentos comuns a todos os funcionários da empresa. Possui os atributos privados `nome`, `cpf` e `salarioBase`, além do método abstrato `calcularSalario()` que obriga cada subclasse a implementar sua própria regra de cálculo. Sobrescreve o método `toString()` para retornar a representação textual padrão do funcionário.

- **`FuncionarioCLT`** (herda de Funcionario): Representa um funcionário regido pela CLT. Aplica acréscimo de **10%** sobre o salário base no cálculo do salário final e concede bônus equivalente a **5%** do salário base. Implementa a interface `Bonificacao` por ter direito a bônus.

- **`FuncionarioPJ`** (herda de Funcionario): Representa um funcionário Pessoa Jurídica. O salário final é igual ao salário base, sem acréscimos. **Não implementa** `Bonificacao`, pois funcionários PJ não recebem bônus.

- **`Gerente`** (herda de Funcionario): Representa um Gerente da empresa. Aplica acréscimo de **30%** sobre o salário base e concede bônus equivalente a **20%** do salário base. Possui o atributo adicional `senha`, utilizado no método `login()`. Implementa as duas interfaces do sistema: `Bonificacao` e `Autenticavel`.

### Camada de Contratos (Interfaces)

- **`Bonificacao`**: Define o método `calcularBonus()`, que retorna o valor do bônus do funcionário. Implementada exclusivamente pelas classes que têm direito a bônus (`FuncionarioCLT` e `Gerente`).

- **`Autenticavel`**: Define o método `login(String senha)`, que recebe a senha digitada e retorna se ela é válida. Implementada exclusivamente pela classe `Gerente`, única que possui autenticação no sistema.

### Camada de Serviços (Lógica de Negócio)

- **`EmpresaService`**: Classe controladora central do sistema. Armazena todos os funcionários em uma única `ArrayList<Funcionario>`, aceitando qualquer subtipo por meio de polimorfismo. Contém toda a lógica de validação e negócio, incluindo: verificação de CPF duplicado antes do cadastro, cálculo da folha salarial, cálculo do total de bônus, busca de funcionários por CPF e busca específica de gerentes. Integra com a classe `PersistenciaService` para carregar os dados ao iniciar e salvar automaticamente após cada cadastro.

- **`PersistenciaService`**: Classe responsável pelo armazenamento permanente dos dados em arquivo de texto (`funcionarios.txt`). Utiliza `BufferedWriter` para gravação e `BufferedReader` para leitura. O formato adotado é CSV simples, com campos separados por ponto e vírgula, e a primeira coluna identifica o tipo do funcionário (`CLT`, `PJ` ou `GERENTE`). Caso o arquivo não exista, retorna uma lista vazia, permitindo que o sistema inicie normalmente.

### Camada Utilitária

- **`FormatadorMoeda`**: Classe utilitária que recebe um valor `double` e retorna a string formatada no padrão monetário brasileiro (R$ 0.000,00). Utilizada exclusivamente na exibição da folha salarial.

### Camada de Apresentação (Interface)

- **`Main`**: Ponto de entrada do programa e responsável pela interação com o usuário via terminal (CLI). Exibe o menu principal com opções de 0 a 7, coleta os dados necessários para cada operação e realiza validações antecipadas (como verificação de CPF duplicado **antes** de solicitar os demais dados). Não contém regras de negócio; toda a lógica é delegada ao `EmpresaService`.

---

## Estrutura de Pacotes

```
empresa
 ├── main         -> classe principal e interface textual com o usuário
 ├── model        -> classes que representam os funcionários (entidades)
 ├── interfaces   -> contratos implementados pelas classes do modelo
 ├── services     -> regras de negócio e persistência dos dados
 └── utils        -> classes utilitárias de apoio
```

### Relacionamentos

- **Herança:** `FuncionarioCLT`, `FuncionarioPJ` e `Gerente` herdam de `Funcionario` (classe abstrata).
- **Implementação:** `FuncionarioCLT` e `Gerente` implementam `Bonificacao`; `Gerente` também implementa `Autenticavel`.
- **Composição:** `EmpresaService` contém uma lista de `Funcionario` e uma instância de `PersistenciaService`.
- **Dependência:** `Main` depende de `EmpresaService` e `FormatadorMoeda` para executar as operações.

---

## Princípios de POO Aplicados

| Princípio | Implementação |
|---|---|
| **Encapsulamento** | Todos os atributos das classes do pacote `model` são `private`, com acesso controlado exclusivamente via getters e setters. Nenhum atributo é acessado diretamente de fora da classe. |
| **Herança** | `FuncionarioCLT`, `FuncionarioPJ` e `Gerente` herdam de `Funcionario` (classe abstrata), reutilizando os atributos (`nome`, `cpf`, `salarioBase`) e seus respectivos getters e setters. |
| **Polimorfismo** | A `ArrayList<Funcionario>` armazena instâncias dos três tipos de funcionário simultaneamente. O método `calcularSalario()` é resolvido em tempo de execução conforme o tipo real do objeto, executando a regra correta para cada subclasse. |
| **Abstração** | `Funcionario` é declarada como `abstract`, impossibilitando sua instanciação direta. O método `calcularSalario()` é declarado como abstrato, forçando cada subclasse a implementar sua própria regra de cálculo. |
| **Interfaces** | `Bonificacao` e `Autenticavel` definem contratos opcionais que as classes do modelo podem ou não cumprir, permitindo que diferentes tipos de funcionário tenham capacidades distintas. |
| **Sobrescrita** | `@Override` é utilizado nos métodos `calcularSalario()`, `calcularBonus()`, `login()` e `toString()` em todas as subclasses. |
| **Sobrecarga** | Três versões do método `cadastrarFuncionario` no `EmpresaService`, cada uma com uma combinação diferente de parâmetros (apenas nome; nome e CPF; nome, CPF e salário). |

---

## Funcionalidades do Sistema

### Opção 1 — Cadastrar Funcionário CLT

Permite cadastrar um novo funcionário regido pela CLT. O sistema solicita o **nome**, o **CPF** e o **salário base** do funcionário. Antes de pedir o salário, o sistema verifica imediatamente se o CPF informado já está em uso. Se já existir um funcionário com aquele CPF, a operação é cancelada e o sistema retorna ao menu principal sem solicitar os demais dados. Após o cadastro bem-sucedido, os dados são salvos automaticamente no arquivo `funcionarios.txt`.

### Opção 2 — Cadastrar Funcionário PJ

Permite cadastrar um novo funcionário Pessoa Jurídica. O sistema solicita o **nome**, o **CPF** e o **salário base**. Assim como no cadastro CLT, a verificação de CPF duplicado é feita imediatamente após o CPF ser digitado, antes de solicitar o salário. Após o cadastro, os dados são salvos automaticamente.

### Opção 3 — Cadastrar Gerente

Permite cadastrar um novo Gerente. Além dos dados básicos (**nome**, **CPF** e **salário base**), o sistema solicita também a **senha** que será utilizada para autenticação. A verificação de CPF duplicado também ocorre antes de solicitar o salário e a senha. Após o cadastro, os dados — incluindo a senha — são salvos automaticamente no arquivo de persistência.

### Opção 4 — Listar Funcionários

Exibe todos os funcionários cadastrados no sistema. Para cada funcionário, mostra: **nome**, **tipo** (CLT, PJ ou Gerente), **CPF**, **salário final** (já com o acréscimo correspondente) e **bônus**. A exibição utiliza polimorfismo: o método `toString()` chamado é a versão correta de cada subclasse, definida em tempo de execução. Caso nenhum funcionário esteja cadastrado, exibe a mensagem "Nenhum funcionário cadastrado."

### Opção 5 — Calcular Folha Salarial

Calcula e exibe o valor total da folha salarial da empresa, somando o salário final de todos os funcionários cadastrados. O cálculo utiliza o método polimórfico `calcularSalario()`, que aplica automaticamente a regra correta para cada tipo de funcionário. O resultado é exibido no formato monetário brasileiro (R$ 0.000,00).

### Opção 6 — Realizar Login de Gerente

Permite que um Gerente faça login no sistema. O processo é dividido em duas etapas:

1. **Identificação:** O sistema solicita o **CPF do gerente** e procura na lista de funcionários, utilizando `instanceof` para garantir que apenas instâncias de `Gerente` sejam consideradas. Se nenhum gerente com aquele CPF for encontrado, exibe mensagem de erro.
2. **Autenticação:** Caso o gerente seja encontrado, o sistema solicita a **senha**. A comparação é feita pelo método `login()` da interface `Autenticavel`, implementado na classe `Gerente`. Se a senha estiver correta, exibe a mensagem "Login realizado com sucesso!"; caso contrário, exibe "Senha incorreta!".

### Opção 7 — Buscar Funcionário por CPF

Permite localizar um funcionário específico pelo CPF. O sistema solicita o **CPF** e percorre a lista de funcionários em busca de uma correspondência. Se encontrar, exibe todos os dados do funcionário (nome, tipo, CPF, salário final e bônus). Caso o CPF não exista na base, exibe a mensagem "Funcionário não encontrado!".

### Opção 0 — Sair

Encerra o sistema exibindo uma mensagem de despedida e fecha o `Scanner` para liberar os recursos. Como o salvamento é automático após cada cadastro, não há risco de perda de dados ao encerrar o programa.

---

## Regras de Negócio

1. **Cálculo de salário por tipo de funcionário:** Funcionários CLT recebem o salário base acrescido de **10%**; funcionários PJ recebem exatamente o salário base, sem acréscimos; gerentes recebem o salário base acrescido de **30%**. Cada regra é implementada na sobrescrita do método `calcularSalario()` da respectiva subclasse.

2. **Cálculo de bônus por tipo de funcionário:** Funcionários CLT recebem bônus equivalente a **5%** do salário base; gerentes recebem bônus equivalente a **20%** do salário base; funcionários PJ não recebem bônus, por não implementarem a interface `Bonificacao`.

3. **Autenticação restrita a Gerentes:** Apenas a classe `Gerente` implementa a interface `Autenticavel` e possui o atributo `senha`. Funcionários CLT e PJ não possuem capacidade de autenticação no sistema.

4. **Unicidade de CPFs (Validação antecipada):** O sistema impede o cadastro de funcionários com CPFs duplicados. A verificação é feita **imediatamente após o CPF ser digitado**, antes de solicitar os demais dados (salário base, senha). Se o CPF já existir, o cadastro é cancelado e o usuário retorna ao menu principal.

5. **Persistência automática em arquivo TXT:** Todos os cadastros são automaticamente salvos no arquivo `funcionarios.txt` no formato CSV (separado por ponto e vírgula). O arquivo é regravado integralmente após cada operação de cadastro, garantindo que os dados estejam sempre atualizados. Ao iniciar o programa, os dados existentes são carregados automaticamente para a memória.

6. **Polimorfismo na folha salarial:** O cálculo da folha salarial total percorre uma única lista contendo todos os tipos de funcionário e chama o método `calcularSalario()` em cada um. A JVM resolve automaticamente qual versão do método deve ser executada conforme o tipo real do objeto, aplicando a regra correta para CLT, PJ ou Gerente.

---

## Como Executar

### Pré-requisitos

- **Java Development Kit (JDK)** 8 ou superior instalado.
- Terminal ou prompt de comando disponível.

### Passo a Passo

1. **Navegue até o diretório do projeto:**
   ```powershell
   cd '.\Sistema-de-Gestao-Empresarial\'
   ```

2. **Compile todos os arquivos Java:**
   ```powershell
   javac -encoding UTF-8 empresa/main/Main.java empresa/model/*.java empresa/interfaces/*.java empresa/services/*.java empresa/utils/*.java
   ```

   O parâmetro `-encoding UTF-8` é necessário porque os arquivos `.java` deste projeto contêm acentos. Sem ele, o `javac` no Windows utiliza o encoding padrão do sistema (`windows-1252`) e gera erros do tipo *"unmappable character"*.

3. **Execute o programa:**
   ```powershell
   java empresa.main.Main
   ```

4. **Interaja com o menu:** Utilize as opções de 0 a 7 para navegar pelas funcionalidades do sistema.

### Exemplo de Uso

```
==============================
 SISTEMA EMPRESARIAL JAVA
==============================

1 - Cadastrar Funcionário CLT
2 - Cadastrar Funcionário PJ
3 - Cadastrar Gerente
4 - Listar Funcionários
5 - Calcular Folha Salarial
6 - Realizar Login de Gerente
7 - Buscar Funcionário por CPF
0 - Sair

Escolha uma opção: 1

--- CADASTRO FUNCIONÁRIO CLT ---

Digite o nome:
João Silva

Digite o CPF:
11122233344

Digite o salário base:
3000

Funcionário CLT cadastrado com sucesso!
```

---

## Estrutura de Arquivos

```
Sistema-Empresarial/
├── README.md                                     # Documentação completa do projeto
├── funcionarios.txt                              # Arquivo gerado automaticamente com os dados
└── empresa/
    ├── interfaces/
    │   ├── Autenticavel.java                     # Contrato para classes que possuem autenticação
    │   └── Bonificacao.java                      # Contrato para classes que recebem bônus
    ├── main/
    │   └── Main.java                             # Classe principal e interface CLI
    ├── model/
    │   ├── Funcionario.java                      # Classe abstrata base de todos os funcionários
    │   ├── FuncionarioCLT.java                   # Funcionário CLT (salário + 10%, bônus 5%)
    │   ├── FuncionarioPJ.java                    # Funcionário PJ (sem acréscimo, sem bônus)
    │   └── Gerente.java                          # Gerente (salário + 30%, bônus 20%, autenticável)
    ├── services/
    │   ├── EmpresaService.java                   # Controladora com toda a lógica de negócio
    │   └── PersistenciaService.java              # Leitura e gravação dos dados em arquivo TXT
    └── utils/
        └── FormatadorMoeda.java                  # Formatação de valores no padrão brasileiro
```

---

## Tecnologias e Recursos Utilizados

- **Java SE** (Standard Edition) — linguagem principal
- **java.util.Scanner** — leitura de entrada do usuário via terminal
- **java.util.ArrayList** — armazenamento dinâmico da lista de funcionários em memória
- **java.io.BufferedWriter / FileWriter** — escrita persistente no arquivo de dados
- **java.io.BufferedReader / FileReader** — leitura do arquivo de dados
- **java.text.NumberFormat** — formatação de valores numéricos
- **java.util.Locale** — definição do padrão regional brasileiro para formatação monetária
