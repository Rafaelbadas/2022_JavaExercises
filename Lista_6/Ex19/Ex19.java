//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex19 {
	public static void main (String[] args) {
		String rept = "S";
		int soma = 0;
		int quant = 10;
		do{
			Scanner ler = new Scanner(System.in);
			System.out.println("Digite o valor de cada mercadoria: ");
			int valor = ler.nextInt();
			for(int i=1;i<=quant;i++){
				soma+=valor;
			}
			System.out.println("Mais mercadorias? (S/N)");
			ler.nextLine();
			rept = ler.nextLine();
			if(rept.equalsIgnoreCase("s"));{
				quant += 10;
			}
		}while(rept.equalsIgnoreCase("s"));
		int media = soma/quant;
		System.out.println("O valor total em estoque é: R$" + soma + "\nA média de valor é: R$" + media);
	}
}

