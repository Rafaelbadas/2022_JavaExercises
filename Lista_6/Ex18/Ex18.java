//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex18 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite o número total de mercadorias no estoque: ");
		int quant = ler.nextInt();
		System.out.println("Digite o valor de cada mercadoria: ");
		int valor = ler.nextInt();
		int soma = 0;
		for(int i=1;i<=quant;i++){
			soma+=valor;
		}
		int media = soma/quant;
		System.out.println("O valor total em estoque é: R$" + soma + "\nA média de valor é: R$" + media);
	}
}

