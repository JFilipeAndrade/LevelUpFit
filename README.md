# 💪 LevelUpFit — Sistema de Gerenciamento de Treinos

O LevelUpFit é uma aplicação desktop desenvolvida em Java com JavaFX, voltada ao gerenciamento e acompanhamento de treinos de academia. O sistema permite a interação entre alunos e personal trainers, oferecendo funcionalidades para cadastro de usuários, gerenciamento de exercícios, montagem de treinos, execução e acompanhamento do histórico de atividades.

O projeto foi desenvolvido como trabalho acadêmico da disciplina de **Estrutura de Dados**, com foco na aplicação prática de estruturas de dados no desenvolvimento de um sistema.

🎯 Funcionalidades

👤 Usuários
- Cadastro de alunos e personal trainers.
- Login e autenticação de usuários.
- Edição de informações pessoais.
- Associação de alunos a personal trainers.
- Gerenciamento de contas.

🏋️ Personal Trainer
- Visualização e gerenciamento de alunos associados.
- Cadastro de exercícios na biblioteca.
- Organização de exercícios por grupos musculares.
- Pesquisa e filtragem de exercícios.
- Montagem de treinos personalizados para os alunos.

💪 Aluno
- Visualização dos treinos disponibilizados pelo personal trainer.
- Execução dos exercícios e acompanhamento das séries.
- Visualização de informações como carga, repetições e descanso.
- Registro automático dos treinos concluídos.
- Consulta ao histórico de atividades realizadas.

 🧠 Estruturas de Dados

Um dos principais objetivos do projeto é aplicar estruturas de dados no desenvolvimento das funcionalidades do sistema.

Foram implementadas as seguintes estruturas:

# Lista Dinâmica Duplamente Encadeada

Implementada de forma genérica (`ListaDinamica<T>`), utilizando nós duplamente encadeados para armazenar e organizar elementos.

É utilizada no gerenciamento de:
- Usuários (alunos e personal trainers).
- Exercícios cadastrados.
- Treinos.
- Histórico de treinos realizados.
- Exercícios registrados em cada treino.

# Fila Dinâmica

Implementada de forma genérica (`FilaDinamica<T>`), utilizando nós encadeados e seguindo a política FIFO (*First In, First Out*).

É utilizada durante a execução dos treinos para organizar a sequência de exercícios.

# Nó Duplamente Encadeado

A classe `NoDuplo<T>` representa os elementos das estruturas encadeadas, mantendo referências para o próximo e o anterior, permitindo a conexão entre os nós.

# 🛠️ Tecnologias Utilizadas

- **Java 26** — Linguagem de programação.
- **JavaFX 26** — Desenvolvimento da interface gráfica.
- **FXML** — Construção e organização das telas.
- **Maven** — Gerenciamento de dependências e compilação.
- **IntelliJ IDEA** — Ambiente de desenvolvimento.

# 📂 Organização do Projeto

```text
LevelUpFit/
├── dados/
│   └── levelupfit.dat
├── src/
│   └── main/
│       ├── java/
│       │   └── br/com/levelupfit/
│       │       ├── controller/
│       │       ├── estruturas/
│       │       │   ├── filaDinamica/
│       │       │   └── listaDinamica/
│       │       ├── model/
│       │       │   ├── exercicio/
│       │       │   ├── treino/
│       │       │   └── usuario/
│       │       ├── repositorio/
│       │       └── Main.java
│       └── resources/
│           └── br/com/levelupfit/view/
├── pom.xml
└── README.md
```

# Descrição dos principais pacotes

- controller: controla as interações entre as telas e as funcionalidades do sistema.
- estruturas: contém as implementações das estruturas de dados utilizadas no projeto.
- model: contém as classes que representam os usuários, exercícios e treinos.
- repositorio: responsável pelo armazenamento, gerenciamento e persistência dos dados.
- resources: contém as interfaces gráficas desenvolvidas em FXML.

# ▶️ Como executar o projeto

# Pré-requisitos

- JDK 26 instalado.
- Maven instalado ou Maven Wrapper configurado.
- IntelliJ IDEA ou outra IDE compatível com Java.
- JavaFX 26 (gerenciado pelas dependências do Maven).

# Executando pela IDE

1. Faça o download ou clone este repositório.
2. Abra a pasta do projeto na IDE.
3. Aguarde o Maven carregar as dependências.
4. Localize a classe `Main.java`.
5. Execute o método `main()`.

# Executando pelo terminal

Na pasta raiz do projeto, execute:

```bash
mvn clean javafx:run
```

Para gerar o arquivo JAR:

```bash
mvn clean package
```

# 💾 Persistência de Dados

O sistema utiliza persistência local por meio de serialização de objetos Java.

Os dados são armazenados automaticamente no arquivo:

```text
dados/levelupfit.dat
```

O arquivo é criado automaticamente quando ocorre o primeiro cadastro ou alteração que precisa ser salva.

Cada cópia do projeto mantém seus próprios dados localmente, sem sincronização entre computadores.

Observação: a persistência por serialização foi utilizada para fins acadêmicos. O sistema não possui criptografia de senhas e não deve ser utilizado para armazenar informações sensíveis em produção.

# 🎓 Objetivo Acadêmico

O LevelUpFit foi desenvolvido com o propósito de demonstrar a aplicação de conceitos de programação orientada a objetos e estruturas de dados em um sistema funcional.

Além da implementação das estruturas, o projeto busca demonstrar como elas podem ser utilizadas para solucionar problemas reais de organização, armazenamento e manipulação de informações.

---

Projeto acadêmico — Disciplina: Estrutura de Dados

LevelUpFit | Sistema de Gerenciamento de Treinos
