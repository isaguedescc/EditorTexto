package editordetexto;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JScrollPane;

public class EditorTexto {
    //Para armazenar o texto que está sendo editado no momento.
    private String textoAtual = "";
    //Definição de atributos do tipo PilhaListaEncadeada e instanciação de dois objetos 
    private PilhaListaEncadeada pilhaDesfazer = new PilhaListaEncadeada();
    private PilhaListaEncadeada pilhaRefazer = new PilhaListaEncadeada();
	
    
    // tira os últimos N caracteres, devolve false se não tinha nada para remover
    public boolean removerUltimosN(int n) {
        if (textoAtual.isEmpty() || n <= 0) {
        return false;
        }
        if (n > textoAtual.length()) {
            n = textoAtual.length();   // não dá para remover mais do que existe
        }
        registrarMudanca(textoAtual.substring(0, textoAtual.length() - n));
        
        
        return true;
    }
    
    // Remove a última linha do documento e registra a alteração para permitir desfaze
    public boolean removerUltimaLinha() {
        if (textoAtual.isEmpty()) {
        return false;
    }

        int fim = textoAtual.endsWith("\n")
            ? textoAtual.length() - 1
            : textoAtual.length();

        int posicao = textoAtual.lastIndexOf("\n", fim - 1);

        String novoTexto;

        if (posicao == -1) {
        novoTexto = "";
        } else {
            novoTexto = textoAtual.substring(0, posicao + 1);
    }

        registrarMudanca(novoTexto);

        return true;
}
    
   // Insere um novo texto no documento e registra o estado anterior na pilha.
    public void inserir(String novo) {
    registrarMudanca(textoAtual + novo + "\n");
}
    
    // Método desfazer verifica se a pilhaDesfazer está vazia e retorna uma mensagem de aviso.
    // Se não estiver vazia, empilha o textoAtual na pilhaRefazer (para poder refazer a ação)
    // e remove o topo da pilhaDesfazer (pop), que passa a ser o novo textoAtual.
    public String desfazer() {
    if (pilhaDesfazer.isEmpty()) {
        return "Não há ações para desfazer";
    }

    // Guarda o estado atual para permitir refazer
    pilhaRefazer.push(textoAtual);

    // Recupera o estado anterior
    textoAtual = pilhaDesfazer.pop();

    atualizarTela();

    return "Ação desfeita";
}
    
    // Método refazer verifica se a pilhaRefazer está vazia e retorna uma mensagem de aviso.
    // Se não estiver vazia, empilha o textoAtual na pilhaDesfazer (para poder desfazer novamente)
    // e remove o topo da pilhaRefazer (pop), que passa a ser o novo textoAtual.
    public String refazer() {
    if (pilhaRefazer.isEmpty()) {
        return "Não há ações para refazer";
    }

    // Guarda o estado atual para permitir desfazer novamente
    pilhaDesfazer.push(textoAtual);

    // Recupera o estado que havia sido desfeito
    textoAtual = pilhaRefazer.pop();

    atualizarTela();

    return "Ação refeita.";
}
	

    // Retorna um diagnóstico mostrando a quantidade de estados armazenados nas duas pilhas
    public String getDiagnostico() {
        return "PILHA DESFAZER (" + pilhaDesfazer.tamanho() + " estados)\n" + pilhaDesfazer
             + "\n\nPILHA REFAZER (" + pilhaRefazer.tamanho() + " estados)\n" + pilhaRefazer;
    }

    // Registra uma alteração, guarda o texto anterior, limpa a pilha de refazer e atualiza a tela.
    private void registrarMudanca(String novoTexto) {
        // Guarda o estado anterior
        pilhaDesfazer.push(textoAtual);
        // Limpa o histórico de refazer
        pilhaRefazer.clear();
        // Atualiza o documento
        textoAtual = novoTexto;
        atualizarTela();
    }
	//método pra atualizar o texto na interface
	private void atualizarTela() {
        texto.setText(textoAtual);
    }

    // Permite escolher onde salvar o documento e exporta o conteúdo em um arquivo .txt
    public void exportarDocumento() {
        JFileChooser seletor = new JFileChooser();
        seletor.setDialogTitle("Salvar documento");
        int resultado = seletor.showSaveDialog(janela);
		
        if (resultado == JFileChooser.APPROVE_OPTION) {
            File arquivo = seletor.getSelectedFile();
            // Adiciona a extensão .txt se necessário
            if (!arquivo.getName().toLowerCase().endsWith(".txt")) {
                arquivo = new File(
                        arquivo.getAbsolutePath() + ".txt"
                );
            }
            try {
                Files.writeString(
                        arquivo.toPath(),
                        textoAtual,
                        StandardCharsets.UTF_8
                );
                JOptionPane.showMessageDialog(
                        janela,
                        "Documento exportado com sucesso!"
                );
            } catch (IOException erro) {
                JOptionPane.showMessageDialog(
                        janela,
                        "Erro ao exportar: " + erro.getMessage(),
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
    //criação da janela
    JFrame janela = new JFrame("Editor de Texto");
    //criação da área de texto
    JTextArea texto = new JTextArea();
    JTextField campoEntrada = new JTextField();
    JTextField campoQuantidade = new JTextField();
    
    // Cria a janela, posiciona os componentes e define as ações de cada botão.
    public void criarInterface(){
    	
    janela = new JFrame("Editor de Texto");

    // Criação dos botões
    JButton desfazer = new JButton("Desfazer");
    desfazer.setBounds(10, 10, 100, 40);

    JButton refazer = new JButton("Refazer");
    refazer.setBounds(120, 10, 100, 40);

    JButton exportar = new JButton("Exportar");
    exportar.setBounds(820, 10, 120, 40);

    JButton inserir = new JButton("Inserir");
    inserir.setBounds(430, 70, 100, 35);

    JButton removerN = new JButton("Remover N Caracteres");
    removerN.setBounds(300, 10, 170, 40);

    JButton diagnostico = new JButton("Exibir Diagnóstico");
    diagnostico.setBounds(650, 10, 160, 40);

    JButton removerLinha = new JButton("Remover Última Linha");
    removerLinha.setBounds(480, 10, 160, 40);
    
    JButton exibir = new JButton("Exibir Texto Atual");
    exibir.setBounds(580, 70, 160, 35);


    // Criação da área de texto
    texto = new JTextArea();
    texto.setEditable(false);
    texto.setLineWrap(true);
    texto.setWrapStyleWord(true);

    JScrollPane rolagem = new JScrollPane(texto);
    rolagem.setBounds(100, 150, 700, 400);


    // Campo para digitar o texto
    campoEntrada = new JTextField();
    campoEntrada.setBounds(100, 70, 320, 35);


    // Campo para informar a quantidade de caracteres
    campoQuantidade = new JTextField();
    campoQuantidade.setBounds(230, 10, 60, 40);


    // Configurações da janela
    janela.setLayout(null);

    janela.setSize(1000, 700);

    janela.setLocationRelativeTo(null);

    janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


    // Adicionando os componentes à janela
    janela.add(desfazer);
    janela.add(refazer);
    janela.add(exportar);
    janela.add(inserir);
    janela.add(removerN);
    janela.add(diagnostico);
    janela.add(removerLinha);
    janela.add(exibir);
    janela.add(rolagem);
    janela.add(campoEntrada);
    janela.add(campoQuantidade);


    // ação do botão inserir para adicionar texto na tela 

    inserir.addActionListener(e -> {
        String textoDigitado = campoEntrada.getText();

        if (!textoDigitado.trim().isEmpty()) {
            inserir(textoDigitado);
            campoEntrada.setText("");
            campoEntrada.requestFocus();
        } else {
            JOptionPane.showMessageDialog(janela, "Digite algum texto!");
        }
    });


    //ação do botão desfazer

    desfazer.addActionListener(e -> {
        String resultado = desfazer();
        JOptionPane.showMessageDialog(janela, resultado, "Desfazer", JOptionPane.INFORMATION_MESSAGE);
    });


    //ação do botão refazer

    refazer.addActionListener(e -> {
        String resultado = refazer();

        JOptionPane.showMessageDialog(janela, resultado, "Refazer", JOptionPane.INFORMATION_MESSAGE);
    });


    //ação do botão de remover N caracteres

    removerN.addActionListener(e -> {
        try {
            int quantidade = Integer.parseInt(campoQuantidade.getText());
            boolean resultado = removerUltimosN(quantidade);
            if (!resultado) {
                JOptionPane.showMessageDialog(janela, "Não foi possível remover. " + "Verifique o texto e a quantidade.");
            }
            campoQuantidade.setText("");

        } catch (NumberFormatException erro) {
            JOptionPane.showMessageDialog(janela,"Digite uma quantidade numérica válida!");
        }
    });


    //ação do botão de remover a ultima linha 

    removerLinha.addActionListener(e -> {
        boolean resultado = removerUltimaLinha();
		
        if (!resultado) {
            JOptionPane.showMessageDialog(janela, "Não existe texto para remover!");
        }
    });


    // ação do botão de exibir o texto escrito
    exibir.addActionListener(e -> {
        if (textoAtual.isEmpty()) {
            JOptionPane.showMessageDialog(janela, "O documento está vazio!");
        } else {
            JOptionPane.showMessageDialog(janela, textoAtual, "Texto Atual", JOptionPane.INFORMATION_MESSAGE);
        }
    });


    //ação do botçao de exibir o diagnóstico
    diagnostico.addActionListener(e -> {
        JTextArea areaDiagnostico = new JTextArea(getDiagnostico(),20,45);
        areaDiagnostico.setEditable(false);
        areaDiagnostico.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JOptionPane.showMessageDialog(janela, new JScrollPane(areaDiagnostico), "Diagnóstico das Pilhas", JOptionPane.INFORMATION_MESSAGE);
    });


    //ação do botão de exportar

    exportar.addActionListener(e -> {
        exportarDocumento();
    });


    // Deixando a janela visível
    janela.setVisible(true);

}

    public static void main(String[] args) {
    	SwingUtilities.invokeLater(() -> {
            EditorTexto editor = new EditorTexto();
            
            editor.criarInterface();
        });
    }
}
