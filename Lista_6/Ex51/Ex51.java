//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex51 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite a sequencia de termos de Fibonacci: ");
		int quant = ler.nextInt();
		int aux = 0;
		int num1 = 0;
		int num2 = 1;
		for(int i = 1;i<= quant;i++){
			System.out.printf("%d ", num1 + num2);
			aux = num2;
			num2 += num1;
			num1 = aux;
		}
	}
}

