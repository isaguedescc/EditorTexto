package editortexto;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JScrollPane;


/**
 *
 * @author isa
 */
public class EditorTexto{
    //Para armazenar o texto que está sendo editado no momento.
    private String textoAtual = "";
    //Definição de atributos do tipo PilhaListaEncadeada e instanciação de dois objetos 
    private PilhaListaEncadeada pilhaDesfazer = new PilhaListaEncadeada();
    private PilhaListaEncadeada pilhaRefazer = new PilhaListaEncadeada();
	
    
 // tira os últimos N caracteres, devolve false se não tinha nada para remover
    public boolean removerUltimosN(int n) {
        if (textoAtual.isEmpty()) {
            return false;
        }
        if (n > textoAtual.length()) {
            n = textoAtual.length();   // não dá para remover mais do que existe
        }
        registrarMudanca(textoAtual.substring(0, textoAtual.length() - n));
        return true;
    }
    
    //Antes de inserir, guarda o textoAtual no topo da pilhaDesfazer
    //Depois limpa a pilhaRefazer e concatena a palavra nova ao textoAtual.
    public void inserir(String novo) {
    	pilhaDesfazer.push(textoAtual);
    	pilhaRefazer.clear();
    	textoAtual = textoAtual + novo;
    }
    
    //Método desfazer verifica se a pilhaDesfazer está vazia e retorna uma string diferente para cada caso:
    //Se estiver vazia, não há estado anterior e retorna a mensagem de aviso
    //Se não, empilha o textoAtual na pilhaRefazer (para poder ser refeito)
    // e o topo da pilhaDesfazer é removido (pop) e vira o novo textoAtual
    public String desfazer() {
        if(pilhaDesfazer.isEmpty()) {
            return "Não há ações para desfazer";
        }
        pilhaRefazer.push(textoAtual);
        textoAtual = pilhaDesfazer.pop();
        return "Ação desfeita";
    }
    
    //Se a pilhaRefazer estiver vazia, retorna o aviso de que não há ações para refazer
    //Se não, empilha o textoAtual na pilhaDesfazer(para poder desfazer de novo)
    //e o topo da pilhaRefazer é removido (pop) e vira o novo textoAtual.
    public String refazer() {
        if(pilhaRefazer.isEmpty()) {
            return "Não há ações para refazer";
        }
        pilhaDesfazer.push(textoAtual);
        textoAtual = pilhaRefazer.pop();
        return "Ação refeita.";
    }
    
    //Método que retorna o textoAtual
    public String getTextoAtual() {
        return textoAtual;
    }
	

    //Modo diagnóstico, mostra as duas pilhas
    public String getDiagnostico() {
        return "PILHA DESFAZER (" + pilhaDesfazer.tamanho() + " estados)\n" + pilhaDesfazer
             + "\n\nPILHA REFAZER (" + pilhaRefazer.tamanho() + " estados)\n" + pilhaRefazer;
    }
    

    public static void main(String[] args) {
    	
        EditorTexto editor = new EditorTexto();
    	
        //Criação da janela, onde componentes poderão ser adicionados
    	JFrame janela = new JFrame("Editor de Texto");
    	
    	//Criação de botões para a janela e definição de suas dimensões
    	JButton desfazer = new JButton("desfazer");
    	desfazer.setBounds(10,10,90,50);	
    	JButton refazer = new JButton("refazer");
    	refazer.setBounds(130,10,90,50);  	
    	JButton exportar = new JButton("exportar");
    	exportar.setBounds(1400,10,90,40);
    	JButton inserir = new JButton("Inserir");
        inserir.setBounds(430, 70, 100, 35);                            	
    	//Criação de uma área de texto, e comandos que o definem como não editável(setEditable(false)),
    	//quebra de linha toda vez que chegar na borda(setlineWrap(true)) e faz uma quebra entre palavras, sem cortar no meio
    	JTextArea texto = new JTextArea();
    	texto.setEditable(false);
    	texto.setLineWrap(true);
    	texto.setWrapStyleWord(true);
    	
    	//Criação de um campo de digitação para o usuário
    	JTextField campoEntrada = new JTextField();
    	campoEntrada.setBounds(100,100,600,600);
    	
        //Desativa o layout automático(deixando nulo), permitindo e tonando obrigatório que a dimensão de cada componente seja informada
    	janela.setLayout(null);
    	//Abre a janela maximizada
    	janela.setExtendedState(JFrame.MAXIMIZED_BOTH);
    	//Permite encerrar o programa assim que a janela é fechada
    	janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    	
    	//Adicionando os componentes a janela
    	janela.add(desfazer);
    	janela.add(refazer);
    	janela.add(exportar);
    	janela.add(texto);
    	janela.add(inserir);
    	janela.add(campoEntrada);
    	//Deixando a janela visível
    	janela.setVisible(true);
    	
        // ação do botão inserir para, adicionar texto na tela 
        inserir.addActionListener( e -> {
            String textoDigitado = campoEntrada.getText(); // pega o que foi digitado
            if(!textoDigitado.isEmpty()){
                editor.inserir(textoDigitado +" ");
                texto.setText(editor.getTextoAtual());
                campoEntrada.setText("");
                campoEntrada.requestFocus();
            }
        });
        
        // ação botao de desfazer
        desfazer.addActionListener(e -> {
            String resultado = editor.desfazer(); 
            texto.setText(editor.getTextoAtual()); // Atualiza o texto na tela
    
            // Se a pilha estava vazia
            if (resultado.equals("Não há ações para desfazer")) {
                JOptionPane.showMessageDialog(janela, resultado, "Aviso", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        
    }

    private void registrarMudanca(String novoTexto) {
        pilhaDesfazer.push(textoAtual); // salva como tava nates de apagar
        pilhaRefazer.clear();
        textoAtual = novoTexto;
    }
}
