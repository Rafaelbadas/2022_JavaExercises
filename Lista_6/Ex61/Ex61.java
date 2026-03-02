//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex61 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.print("Digite a quantidade de termos a serem impressos: ");
		int quant = ler.nextInt();
		double soma = 0;
		for(int i = 0;i < quant * 2;i += 2){
			System.out.printf("%d/%d ", i + 2, i + 1);
			if(i < (2*(quant - 1))){
				System.out.printf("+ ", i + 2, i + 1);
			}
			soma += (double)(i + 2)/(double)(i + 1);
		}
		System.out.print("\nA soma dos termos impressos é " + soma);
	}
}

