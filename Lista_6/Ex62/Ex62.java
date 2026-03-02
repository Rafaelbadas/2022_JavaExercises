//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex62 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.print("Digite a quantidade de termos a serem impressos: ");
		int quant = ler.nextInt();
		double soma = 0;
		boolean troca = false;
		for(int i = 0;i < quant * 2;i += 2){
			if(troca == true){
				System.out.printf("%d/%d ", i + 2, i + 1);
				if(i < (2*(quant - 1))){
					System.out.printf("+ ");
				}
				soma += (double)(i + 2)/(double)(i + 1);
				troca = false;
			}
			else{
				System.out.printf("%d/%d ", i + 2, i + 1);
				if(i < (2*(quant - 1))){
					System.out.printf("- ");
				}
				soma -= (double)(i + 2)/(double)(i + 1);
				troca = true;
			}
		}
		System.out.print("\nA soma dos termos impressos é " + soma);
	}
}

