//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex8 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite o horário de inicio e fim de um jogo de xadrez, com um máximo de 24 horas(0 para indicar meia-noite): ");
		int inicio = ler.nextInt();
		int fim = ler.nextInt();
		int duracao = 0;
		if(fim > inicio && fim < 24 && fim < 24){
			duracao = fim - inicio;
			System.out.println("A partida teve " + duracao +" hora(s)!");
		}else if(inicio > fim && fim < 24 && fim < 24){
			duracao = 24-inicio+fim;
			System.out.println("A partida teve " + duracao +" hora(s)!");
		}else 
		if(inicio == fim){
			System.out.println("A partida teve 24 horas!");
		}
		else 
		if(fim >= 24 || inicio >= 24){
			System.out.println("Horário inexistente.");
		}
	}
}

