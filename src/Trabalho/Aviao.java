package Trabalho;

// Classe básica pra poder salvar os aviões que a gente criar,
//poderia ter colocado um toStreing aqui pra poder demonstrar cada avião,mas é desperdício de tempo.
public class Aviao {
	public int id;
	public int combus;
	public int tempoEntrada;

	public Aviao(int id, int combus, int tempoEntrada) {
		this.id = id;
		this.combus = combus;
		this.tempoEntrada = tempoEntrada;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getCombus() {
		return combus;
	}

	public void setCombus(int combus) {
		this.combus = combus;
	}

	public int getTempoEntrada() {
		return tempoEntrada;
	}

	public void setTempoEntrada(int tempoEntrada) {
		this.tempoEntrada = tempoEntrada;
	}
}
