# 📝 Editor de Texto com Pilha

Protótipo funcional de um editor de texto com interface gráfica desenvolvido em **Java (Swing)** para a disciplina de **Estruturas de Dados I** (IFTO – Campus Araguaína). O sistema gerencia todo o histórico de alterações (Desfazer e Refazer) por meio da estrutura de dados **Pilha** implementada do zero com lista encadeada.

---

## 🚀 Funcionalidades

* **Inserir Texto:** Adiciona palavras ou frases ao documento, empilhando o estado anterior em `pilhaDesfazer` e esvaziando a `pilhaRefazer`.
* **Remover / Apagar Texto:** Remove os últimos *N* caracteres do texto atual, registrando o estado anterior na `pilhaDesfazer`.
* **Desfazer (Undo):** Reverte a última alteração realizada seguindo o princípio **LIFO** (*Last-In, First-Out*), movendo o estado atual para `pilhaRefazer` e restaurando o topo de `pilhaDesfazer`. Caso não haja ações para desfazer, exibe uma mensagem informativa sem encerrar abruptamente.
* **Refazer (Redo):** Reaplica a última ação desfeita, movendo o estado atual de volta para `pilhaDesfazer` e restaurando o topo de `pilhaRefazer`.
* **Exibir Texto Atual:** Mostra na tela o conteúdo atualizado do documento.
* **Modo Diagnóstico (Visualização das Pilhas):** Exibe o estado interno atual das pilhas `Desfazer` e `Refazer` (do topo para a base), permitindo auditar o comportamento da estrutura em tempo real.
* **Exportar Documento:** Salva o conteúdo atual do editor em um arquivo `.txt` local.

---

## 🛠️ Tecnologias e Estrutura do Projeto

* **Linguagem:** Java (JDK 8+)
* **Interface Gráfica:** Java Swing (`JFrame`, `JTextArea`, `JTextField`, `JButton`, `JOptionPane`)
* **Estrutura de Dados:** TAD Pilha com alocação dinâmica (Lista Encadeada), implementando explicitamente os métodos `push`, `pop`, `peek`, `isEmpty` e `clear`.

### Organização dos Arquivos

```text
src/
└── editortexto/
    ├── No.java                   # Representa cada nó da lista encadeada (dado + referência para o próximo)
    ├── PilhaListaEncadeada.java  # Implementação própria da Pilha (push, pop, peek, isEmpty, clear, tamanho)
    └── EditorTexto.java          # Lógica principal do editor, gerenciamento das duas pilhas e interface gráfica
```

---

## 🧠 Alocação Dinâmica vs. Alocação Estática

O uso da estrutura de dados **Pilha** para implementar as funções de **Desfazer** e **Refazer** apoia-se no princípio de funcionamento **LIFO** (*Last-In, First-Out*), no qual o último elemento adicionado é o primeiro elemento a ser removido.

Para atender a esse comportamento, o editor de texto utiliza duas pilhas com **alocação dinâmica** por meio da estrutura de dados **lista encadeada**. A construção de referências na lista encadeada permite que os dados armazenados guardem, no mesmo espaço de memória, o endereço do próximo dado que será inserido. Além disso, utiliza-se uma variável de referência chamada `topo`, responsável por guardar o endereço do último elemento dentro da pilha.

### Diferenças entre as Abordagens

* **Alocação Estática:** Baseada em vetores com capacidade previamente estabelecida (limitação explícita de tamanho). Caso a pilha fique cheia, torna-se necessário criar um novo vetor maior e transferir as informações armazenadas.
* **Alocação Dinâmica:** Não possui limitação explícita de tamanho — o espaço disponível é determinado apenas pela quantidade de memória livre existente no sistema. Permite que a estrutura cresça ou diminua dinamicamente conforme a execução.

### Complexidade de Tempo e Escolha da Abordagem

| Operação | Alocação Dinâmica | Alocação Estática |
| :--- | :---: | :---: | 
| **Inserção (`push`)** | O(1) | O(1) |
| **Remoção (`pop`)** | O(1) | O(1) |

**Por que a alocação dinâmica foi escolhida?**  
Tanto inserções quanto remoções de elementos na pilha, sejam realizadas com alocação dinâmica ou estática, apresentam complexidade **$O(1)$**, pois ocorrem diretamente e unicamente no topo. No entanto, a escolha da abordagem não se limita apenas à complexidade de tempo, considerando também as necessidades e características do sistema.

Nesse sentido, a **alocação dinâmica** mostra-se mais eficaz e adequada para um editor de texto devido à sua **flexibilidade de armazenamento**: ela adapta-se à medida que a pilha cresce ou diminui conforme as ações executadas pelo usuário, sem depender de uma capacidade previamente estabelecida e evitando o custo **O(n)** decorrente do redimensionamento de vetores quando uma pilha estática atinge seu limite.

---

## 👨‍💻 Autoria
 **Integrantes:**
 
- [@isaguedescc](https://github.com/isaguedescc)
- [@LeilaneCampos](https://github.com/LeilaneCampos)
- [@izaguedess](https://github.com/izaguedess)
