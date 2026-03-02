//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex57 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite a quantidade de números perfeitos: ");
		int quant = ler.nextInt();
		int quantfeito = 1;
		for(int i = 1;quantfeito<= quant;i++){
			int divisoma = 0;
			for(int j=1;j<=i/2;j++){
				if(i % j == 0){
					divisoma += j;
				}
			}
			if(i == divisoma){
				quantfeito++;
				System.out.printf("%d é perfeito\n",i);
			}
		}
	}
}

