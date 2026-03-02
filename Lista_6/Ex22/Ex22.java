//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex22 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int maior = 0;
		int media = 0;
		int soma = 0;
		System.out.println("Digite o preço de 15 produtos: ");
		for(int i=1;i<=15;i++){
			int quant = ler.nextInt();
			soma += quant;
			if(maior <= quant){
				maior = quant;
			}
		}
		media = soma/15;
		System.out.println("O maior preço é: R$" + maior + "\nA média dos preços é: R$" + media);
	}
}

