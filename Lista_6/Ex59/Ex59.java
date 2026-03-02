//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex59 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite os dois primeiros termos: ");
		int num1 = ler.nextInt();
		int num2 = ler.nextInt();
		int aux = 0;
		System.out.println("Digite a quantidade a ser gerada: ");
		int quant = ler.nextInt();
		if(num1 > num2){
			aux = num2;
			num2 = num1;
			num1 = aux;
			aux = 0;
		}
		for(int i = 1;i<=quant;i++){
			System.out.printf("%d ", num1 + num2);
			aux = num2;
			num2 += num1;
			num1 = aux;
		}
	}
}

