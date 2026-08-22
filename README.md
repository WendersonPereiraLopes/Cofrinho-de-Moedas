# 🪙 Cofrinho de Moedas – Sistema de Gerenciamento de Moedas

<p > <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white" alt="Java"/> <img src="https://img.shields.io/badge/version-1.0.0-blue?style=for-the-badge" alt="Version"/> <img src="https://img.shields.io/badge/status-concluído-brightgreen?style=for-the-badge" alt="Status"/> <img src="https://img.shields.io/badge/IDE-Eclipse-2C2255?style=for-the-badge&logo=eclipse&logoColor=white" alt="IDE"/> <img src="https://img.shields.io/badge/license-MIT-lightgrey?style=for-the-badge" alt="License"/> </p>

## 📖 Sobre o Projeto

O **Cofrinho de Moedas** é um sistema interativo desenvolvido em Java que simula um cofrinho virtual. Com uma interface simples via terminal, o usuário pode:

- Adicionar moedas de diferentes países (Real, Dólar e Euro);

- Remover moedas específicas (Valor igual ao adicionado);

- Listar todas as moedas armazenadas;

- Calcular o valor total convertido para Real (BRL).

O projeto foi elaborado para aplicar os conceitos fundamentais de **Programação Orientada a Objetos**, com ênfase em **herança**, **polimorfismo** e **abstração**.

## ⚙️ Funcionalidades

|Opção|Decrição|
|:----|:-------|
|**1 - Adicionar Moedas**|Insere uma nova moeda no cofrinho, escolhendo entre Real, Dólar ou Euro.|
|**2 - Remover Moedas**|Remove uma moeda existente, selecionada por um índice visual.|
|**3 - Listar Moedas**|Exibe todas as moedas atualmente guardadas com seus valores.|
|**4 - Total de Moedas**|Calcula o valor total convertido para Real, utilizando taxas de câmbio fixas.|
|**0 - Sair**|Encerra o programa|

## 📋 Pré-requisitos

- **Java JDK 8** ou superior

- **Eclipse IDE** (recomendado) ou qualquer outra IDE compatível

## 🚀 Instalação e Execução

### Via Eclipse

1. Baixe o arquivo ZIP do projeto.

2. Descompacte em uma pasta de sua preferência.

3. No Eclipse, vá em `File > Import... > General > Existing Projects into Workspace`.

4. Selecione a pasta descompactada e clique em `Finish`.

5. Localize a classe `Principal.java` no pacote `empresa`.

6. Clique com o botão direito e selecione `Run As > Java Application`.

### Via Linha de Comando

Navegue até o diretório `src` e execute:

```bash
javac empresa/*.java
java empresa.Principal
```

## 🎮 Como Utilizar

Ao iniciar o programa, o menu principal é exibido:

```text
==== Seja Bem-Vindo ao Sistema de Cofrinho ====

1 - Adicionar Moedas
2 - Remover Moedas
3 - Listar Moedas
4 - Total de Moedas
0 - Sair

Escolha uma das opções:
```

### ➕ Adicionar Moedas (opção 1)

1. Escolha o tipo:

```text
1 - Dolar
2 - Euro
3 - Real

Escolha qual moeda deseja adicionar:
```
2. Informe o valor (use ponto como separador decimal, ex.: `10.50`)

3. A moeda será guardada automaticamente.

> **Obs:** Caso o separador decimal não funcionar com ponto, utilize à vírgula. 

### ➖ Remover Moedas (opção 2)

1. O sistema lista todas as moedas com índices:

```text
1 - Dolar
2 - Euro
3 - Real
```

2. Digite o número do índice da moeda que deseja remover: 

```text

Escolha qual moeda deseja remover:
1
```

3.  Coloque o valor para remover: 

```text
Digite o Valor:
5.85

Moeda removida com sucesso!
```

> **Obs:** O valor precisa ser exato que foi adcionado, utilizei o método `equals` e `hashCode` para comparar o valor do objeto. 

### 📋 Listar Moedas (opção 3)

1. Exibe todas as moedas armazenadas com seus valores:

```text
Dolar: 5.85
Euro: 6.07
Real: 10.00
```

### 💰 Calcular Total (opção 4)

1. Converte todas as moedas para Real e exibe o valor total:

```text
Total de Moedas: R$ 15.00
```

### 🚪 Sair (opção 0)

1. Encerra o sistema:

```text
Sistema encerrado...
```

## 🏗️ Arquitetura do Projeto

O código está organizado no pacote empresa, com as seguintes classes:

```bash
Cofrinho-de-Moedas/
├── src/
│   └── empresa/
│       ├── Principal.java      # Ponto de entrada e menu interativo
│       ├── Cofrinho.java       # Gerencia a lista de moedas
│       ├── Moeda.java          # Classe abstrata (mãe)
│       ├── Real.java           # Subclasse para Real
│       ├── Dolar.java          # Subclasse para Dólar
│       └── Euro.java           # Subclasse para Euro
├── .classpath                  # Configuração de classpath do Eclipse
├── .gitignore                  # Arquivos ignorados pelo Git
├── .project                    # Configuração do projeto Eclipse
├── LICENSE                     # Licença MIT
└── README.md                   # Este documento (documentação completa)
```

### Diagrama de Classes

```mermaid
classDiagram
    class Moeda {
        double valor
        +info()
        +converter()
    }
    <<abstract>> Moeda

    class Real {
        +info()
        +converter()
    }

    class Dolar {
        +info()
        +converter()
    }

    class Euro {
        +info()
        +converter()
    }

    class Cofrinho {
        -listaMoedas
        +adicionar(Moeda)
        +remover(Moeda)
        +listagemMoedas()
        +totalConvertido()
    }

    Moeda <|-- Real
    Moeda <|-- Dolar
    Moeda <|-- Euro
    Cofrinho "1" o--> "*" Moeda 
```

## 🧠 Decisões Técnicas

1. **Herança:** A classe `Moeda` define atributos e métodos comuns; as subclasses implementam a conversão de forma específica.

2. **Polimorfismo:** O cofrinho armazena objetos do tipo `Moeda`, permitindo tratar todos os tipos uniformemente.

3. **ArrayList:** Estrutura de dados escolhida pela simplicidade e eficiência nas operações.

4. **Tratamento de exceções:** Bloco  `try-catch` garantem robustez contra entradas inválidas.

5. **Taxas de câmbio fixas** (apenas para simulação):

    - Dólar --> Real: 1 USD = R$ 5.19

    - Euro --> Real: 1 EUR = R$ 6.07

    - Real --> Real: 1 BRL = R$ 1.00

## 📄 Licença

Este projeto está sob a Licença MIT. Consulte o arquivo [`LICENSE`](LICENSE) para mais informações.