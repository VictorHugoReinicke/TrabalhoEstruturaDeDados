package Trabalho;

public class Main {
	public static void main(String[] args) {

		Aeroporto aeroporto = new Aeroporto();

		for (int t = 1; t <= 10; t++) {
			aeroporto.executarCiclo(t);
			aeroporto.imprimirRelatorio();

			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
			}

			// Checkup das coisas q o professor pediu antes de enviar:
//			a) O conteúdo atualizado de cada uma das 4 filas (IDs dos aviões). V
//			b) O tempo médio de espera para decolagem; V( caso o professor queira testar se o cálculo tá certo, el tem que ir no meu gerarChegadas e trocar o valor do num pousos pra outro que não seja 2_
//			c) O tempo médio de espera para aterrissagem; V
//			d) O número total de aviões que aterrissaram em situação de emergência (reserva de combustível crítica).V
		}
	}
}
