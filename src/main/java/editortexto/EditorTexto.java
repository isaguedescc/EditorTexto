package editortexto;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 *
 * @author isa
 */
public class EditorTexto {
	
	private String textoAtual = "";
    private PilhaListaEncadeada pilhaDesfazer = new PilhaListaEncadeada();
    private PilhaListaEncadeada pilhaRefazer = new PilhaListaEncadeada();

    // Devolve o texto atual 
    public String getTextoAtual() {
        return textoAtual;
    }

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
	
    public String desfazer() {
        if (pilhaDesfazer.isEmpty()) {
            return "Não há ações para desfazer";
        }
        pilhaRefazer.push(textoAtual);
        textoAtual = pilhaDesfazer.pop();
        return "Ação desfeita";
    }
    
    public String refazer() {
        if (pilhaRefazer.isEmpty()) {
            return "Não há ações para refazer";
        }
        pilhaDesfazer.push(textoAtual);
        textoAtual = pilhaRefazer.pop();
        return "Ação refeita.";
    }
    
    public String getTextoAtual() {
        return textoAtual;
    }
    
    public void inserir(String novo) {
    	pilhaDesfazer.push(textoAtual);
    	pilhaRefazer.clear();
    	textoAtual = textoAtual + novo;
    }

	// Modo diagnóstico, mostra as duas pilhas
    public String getDiagnostico() {
        return "PILHA DESFAZER (" + pilhaDesfazer.tamanho() + " estados)\n" + pilhaDesfazer
             + "\n\nPILHA REFAZER (" + pilhaRefazer.tamanho() + " estados)\n" + pilhaRefazer;
    }
}
	

    public static void main(String[] args) {
    	
    	EditorTexto editor = new EditorTexto();
    	
    	JFrame janela = new JFrame();
    	
    	JButton botao = new JButton("desfazer");
    	botao.setBounds(10,10,90,50);
    	
    	//botao.addActionListener(new ActionListener() {
    		//??AÇÕES PARA OS BOTÕES
    	//});
    	
    	
    	JButton botao2 = new JButton("refazer");
    	botao2.setBounds(130,10,90,50);
    	
    	
    	JTextArea texto = new JTextArea();
    	texto.setBounds(90,80,1350,710);
    	
    	
    	janela.setLayout(null);
    	janela.setExtendedState(JFrame.MAXIMIZED_BOTH);
    	janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    	janela.setVisible(true);
    	
    	janela.add(botao);
    	janela.add(texto);
    	janela.add(botao2);
    	
    	
    	
    	
    
    }
}
