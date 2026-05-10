package Trabalho;

import java.util.Random;

//Essa classe aqui é basicamente a principal
public class Aeroporto {

	private FilaDinamica pouso1 = new FilaDinamica();
	private FilaDinamica pouso2 = new FilaDinamica();
	private FilaDinamica decolagem1 = new FilaDinamica();
	private FilaDinamica decolagem2 = new FilaDinamica();

	private int idP = 1; // Impar pra pouso
	private int idD = 2; // Par pra decolar

	private int totalP = 0;
	private int totalD = 0;
	private int totalEmergencias = 0;
	private double somaEsperaP = 0;
	private double somaEsperaD = 0;

	private Random random = new Random();

	public void executarCiclo(int tempoAtual) {

		// BASICAMENTE É AQUI ONDE ACONTECE O FLUXO DE APRESENTAR O QUE TÁ ROLANDO,
		// GERAR NOVAS CHEGADAS E ATUALIZAR O COMBUSTÍVEL NAS FILAS.

		// Processamento das pistas
		System.out.println("Ação aos " + tempoAtual + " segundos"); // deixei fixo em segundos, pq não acho que o
																	// professor vai querer fazer um teste que leve
																	// minutos
		processarPista(1, pouso1, decolagem1, tempoAtual);
		processarPista(2, pouso2, decolagem2, tempoAtual);

		// Antes tava dando um problema na parte de apresentar a fila de pouso, daí eu
		// só joguei pra cá a chamada das chegadas
		gerarChegadas(tempoAtual);

		// daí é só diminuir o valor do combustível de quem tá ainda na fila
		atualizarCombustivel();
	}

	// função que faz a chegada de novos aviões
	private void gerarChegadas(int tempoAtual) {
		// Pouso
		int numPousos = random.nextInt(3); // Faz aparecer um número entre 0 a 2
		for (int i = 0; i < numPousos; i++) {
			Aviao a = new Aviao(idP, random.nextInt(20) + 1, tempoAtual);
			idP += 2; // garante ser sempre impar
			// aqui é o balanceamento, coloca na menor fila
			if (pouso1.getTamanho() <= pouso2.getTamanho())
				pouso1.enqueue(a);
			else
				pouso2.enqueue(a);
		}

		// Decolagem
		int numDecolagens = random.nextInt(3); // Mesma coisa que no pouso
		for (int i = 0; i < numDecolagens; i++) {
			Aviao a = new Aviao(idD, 999, tempoAtual); // Decolagem não cai por combustível
			idD += 2; // garante ser sempre par
			if (decolagem1.getTamanho() <= decolagem2.getTamanho())
				decolagem1.enqueue(a);
			else
				decolagem2.enqueue(a);
		}
	}

	private void processarPista(int nPista, FilaDinamica filaPouso, FilaDinamica filaDecol, int tempoAtual) {
		// ifs sobre a prioridade de cada avião(sem combustível, pouso e decolagem

		if (!filaPouso.vazia() && filaPouso.peek().getCombus() <= 1) {
			Aviao a = filaPouso.dequeue();
			registrarPouso(nPista, a, tempoAtual, true);
		} else if (!filaPouso.vazia()) {
			Aviao a = filaPouso.dequeue();
			registrarPouso(nPista, a, tempoAtual, false);
		} else if (!filaDecol.vazia()) {
			Aviao a = filaDecol.dequeue();
			somaEsperaD += (tempoAtual - a.getTempoEntrada()); // Espera da Decolagem
			totalD++; // Aumenta o total de decolagem
			System.out.println("[Pista " + nPista + "] Decolagem concluída: ID " + a.getId());
		}
	}

	private void registrarPouso(int nPista, Aviao a, int tempoAtual, boolean emergencia) {

		somaEsperaP += (tempoAtual - a.getTempoEntrada()); // Calculo pra poder definir a espera dos pousos
		totalP++; // Aumenta o total dos posos
		if (emergencia)
			totalEmergencias++;
		System.out.println("[Pista " + nPista + "] Pouso concluído: ID " + a.getId() + (emergencia ? " (EMERGÊNCIA)" : ""));
		System.out.println("");
	}

	private void atualizarCombustivel() {
		pouso1.reduzirCombustivelGeral();
		pouso2.reduzirCombustivelGeral();
	}

	// Apresentação do aeroporto
	public void imprimirRelatorio() {
		System.out.println("STATUS ATUAL DO AEROPORTO");
		System.out.println("========FILA DE POUSOS========");
		System.out.print("Pista 1: ");
		pouso1.mostrarFila();
		System.out.print("Pista 2: ");
		pouso2.mostrarFila();
		System.out.println("========FILA DE DECOLAGENS========");
		System.out.print("Pista 1: ");
		decolagem1.mostrarFila();
		System.out.print("Pista 2: ");
		decolagem2.mostrarFila();

		if (totalP > 0)
			System.out.printf("Tempo médio de espera pra pousar: %.2f", (somaEsperaP / totalP));
		if (totalD > 0)
			System.out.printf(" Tempo Médio de espera pra decolar: %.2f", (somaEsperaD / totalD));
		System.out.println(" Total de pousos de emergência: " + totalEmergencias);
		System.out.println("");
	}

}
