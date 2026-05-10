package Trabalho;

public class FilaDinamica implements IFila {

	private Nodo inicio;
	private Nodo fim;
	private int tamanho = 0;

	public FilaDinamica() {
		inicio = null;
		fim = null;
	}

	@Override
	public boolean vazia() {
		return inicio == null;
	}

	public int getTamanho() {
		return tamanho;
	}

	@Override
	public void enqueue(Aviao dado) {
        Nodo novoNodo = new Nodo(dado);
        if (vazia()) {
            inicio = novoNodo;
            fim = novoNodo;
        } else {
            fim.setProx(novoNodo);
            fim = novoNodo;
        }
        tamanho++;
    }

	// ESSE MÉTODO É O REMOVER;
	@Override
	public Aviao dequeue() { // Retorno mudou para Avia
        if (vazia()) return null;

        Aviao aviaoRemovido = inicio.getDado(); // Pega aviao completo
        inicio = inicio.getProx();

        if (inicio == null) fim = null;
        
        tamanho--; // Decrementa o tamanho
        return aviaoRemovido;
    }

	@Override
	public Aviao peek() {
		if (vazia()) return null;
        return inicio.getDado();
	}
	
	public void reduzirCombustivelGeral() {
        Nodo aux = inicio;
        while (aux != null) {
            // Reduz o combustível do avião dentro do nodo
            int cAtual = aux.getDado().getCombus();
            aux.getDado().setCombus(cAtual - 1);
            aux = aux.getProx();
        }
    }

	@Override
	public void mostrarFila() {
        if (vazia()) {
            System.out.println("Vazia");
            return;
        }
        Nodo aux = inicio;
        while (aux != null) {
            System.out.print(aux.getDado().getId() + " "); // Imprime apenas o id para facilitar leitura
            aux = aux.getProx();
        }
        System.out.println();
    }

}
