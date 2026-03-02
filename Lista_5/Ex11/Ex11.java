//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex11 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite dois valores númericos: ");
		int num1 = ler.nextInt();
		int num2 = ler.nextInt();
		String algmc = ler.nextLine(); //não sei porque, mas nesse arquivo em especifico, só funcionou o input da string
		String nova = ler.nextLine(); //quando eu escrevi a de baixo, mas quando estava só uma, ele passava direto e encerrava
		int total = 0;
		char opcao = nova.charAt(0);
		if(opcao == '+'){
			total = num1 + num2;
		}else
		if(opcao =='-'){
			total = num1 - num2;
		}else
		if(opcao == '*'){
			total = num1 * num2;
		}else
		if(opcao == '/'){
			total = num1 / num2;
		}
		System.out.println("Número 1: " + num1 + "\nNúmero 2: " + num2 + "\nOpção: " + opcao + "\nResultado: " + total);
	}
}

