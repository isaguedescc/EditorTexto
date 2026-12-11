/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package editortexto;

/**
 *
 * @author isa
 */
public class PilhaListaEncadeada {
    private No topo; // Referência ao nó no topo da pilha (o início da lista)
    private int tamanho; // Para rastrear o número de elementos

    /**
     * Construtor da PilhaListaEncadeada.
     */
    public PilhaListaEncadeada() {
        this.topo = null; // Pilha começa vazia
        this.tamanho = 0;
    }

    /**
     * Verifica se a pilha está vazia.
     * @return true se a pilha estiver vazia, false caso contrário.
     */
    public boolean estaVazia() {
        return topo == null;
    }

    /**
     * Adiciona um elemento ao topo da pilha (operação PUSH).
     * O novo nó se torna o novo 'topo'.
     * @param dado O valor a ser adicionado.
     */
    public void push(int dado) {
        No novoNo = new No(dado);

        // O 'próximo' do novo nó aponta para o antigo topo
        novoNo.proximo = topo;

        // O 'topo' agora é o novo nó
        topo = novoNo;
        tamanho++;
        System.out.println("Elemento " + dado + " adicionado ao topo.");
    }

    /**
     * Remove e retorna o elemento do topo da pilha (operação POP).
     * @return O dado do nó removido.
     * @throws IllegalStateException se a pilha estiver vazia.
     */
    public int pop() {
        if (estaVazia()) {
            throw new IllegalStateException("Pilha vazia! Não é possível remover elementos.");
        }

        // 1. Guarda o dado do nó a ser removido
        int dadoRemovido = topo.dado;

        // 2. Move o 'topo' para o próximo nó
        topo = topo.proximo;

        tamanho--;
        System.out.println("Elemento " + dadoRemovido + " removido do topo.");
        return dadoRemovido;
    }

    /**
     * Retorna o elemento do topo sem removê-lo (operação PEEK).
     * @return O dado do nó no topo.
     * @throws IllegalStateException se a pilha estiver vazia.
     */
    public int peek() {
        if (estaVazia()) {
            throw new IllegalStateException("Pilha vazia! Não há elemento no topo.");
        }
        return topo.dado;
    }

    /**
     * Retorna o número de elementos na pilha.
     * @return O tamanho atual da pilha.
     */
    public int tamanho() {
        return tamanho;
    }
    
}
