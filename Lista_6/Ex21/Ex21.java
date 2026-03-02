//Rafael Augusto Sabino da Silva
import java.util.Scanner;
import java.lang.Math;
public class Ex21 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int alea = 0;
		int maior = 0;
		int media = 0;
		int soma = 0;
		System.out.println("Digite a quantidade de números a serem gerados: ");
		int quant = ler.nextInt();
		for(int i=1;i<=quant;i++){
			alea = (int)(Math.random()*101);
			soma += alea;
			if(maior <= alea){
				maior = alea;
			}
		}
		media = soma/quant;
		System.out.println("O maior número é: " + maior + "\nA média dos números é: " + media);
	}
}

