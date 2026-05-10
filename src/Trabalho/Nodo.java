package Trabalho;

public class Nodo {
// Primeira coisa que eu tenho que fazer é ajustar esse meu nodo(na aula a gente tava trabalhando só com int,
// mas como vai ter q ser um obj vou colocar como Aviao);
	public Nodo(Aviao dado) {
		super();
		this.dado = dado;
		this.prox = null;
	}

	private Aviao dado;
	private Nodo prox; // Essa var vai guardar um outro NODO( no caso o endereço do próximo NODO)

	public Aviao getDado() {
		return dado;
	}

	public void setDado(Aviao dado) {
		this.dado = dado;
	}

	public Nodo getProx() {
		return prox;
	}

	public void setProx(Nodo prox) {
		this.prox = prox;
	}

}
